#!/usr/bin/env python3
"""Create local heritage product fixtures through real RuoYi APIs only.

The utility is intentionally local/dev-only.  It performs read-only SQL
queries for merchants, delivery templates and idempotency markers because the
current backend has no merchant listing endpoint, but all writes go through
Admin APIs.  It refuses to write anything unless exactly six enabled top-level
categories (each with an enabled leaf) are returned by the Category API.
"""
from __future__ import annotations

import argparse
import itertools
import json
import os
import re
import subprocess
import sys
from dataclasses import asdict, dataclass
from datetime import datetime, timezone
from pathlib import Path
from typing import Any

import requests
from PIL import Image, ImageDraw, ImageFont

ROOT = Path(__file__).resolve().parents[1]
DATA = ROOT / "data"
IMAGES = ROOT / "tmp" / "heritage-seed-images"
SEED_JSON = DATA / "heritage-product-seed.json"
RESULT_JSON = DATA / "heritage-product-seed-result.json"
MARKER = "DEV_HERITAGE_"

FIXED_CATEGORIES = {
    "传统美术": ["剪纸", "年画", "刺绣", "陶瓷绘艺", "雕刻工艺", "书画文创"],
    "传统技艺": ["蓝染布艺", "竹编工艺", "陶艺茶具", "木作工艺", "漆器工艺", "手工编织"],
    "传统民俗": ["香囊挂饰", "节庆礼盒", "民俗摆件", "祈福饰品", "传统玩具", "民俗家居"],
    "传统医药": ["艾草护理", "草本香囊", "养生茶饮", "理疗器具", "足浴护理", "草本伴手礼"],
    "传统戏曲": ["戏曲脸谱", "戏曲服饰周边", "戏曲文创摆件", "戏曲饰品", "戏曲文具", "戏曲礼盒"],
    "非遗美食": ["传统糕点", "地方茶点", "非遗茶饮", "节令食品", "手工酱料", "地方特产礼盒"],
}
LEGACY_ROOT_NAMES = {"非遗手工艺品", "非遗文创", "非遗服饰", "非遗食品"}
CATEGORY_SLUGS = {"传统美术": "ART", "传统技艺": "CRAFT", "传统民俗": "FOLK",
                  "传统医药": "MEDICINE", "传统戏曲": "OPERA", "非遗美食": "FOOD"}
FIXED_THEME_INDEX = {"传统美术": 0, "传统技艺": 1, "传统民俗": 5,
                     "传统医药": 4, "传统戏曲": 6, "非遗美食": 3}


class SeedBlocked(RuntimeError):
    def __init__(self, message: str, category_count: int | None = None):
        super().__init__(message)
        self.category_count = category_count


@dataclass(frozen=True)
class Category:
    id: int
    parent_id: int
    name: str
    status: int


@dataclass(frozen=True)
class Merchant:
    id: int
    merchant_no: str
    name: str
    shop_id: int
    shop_name: str


def env(key: str, default: str | None = None) -> str | None:
    value = os.environ.get(key)
    return value if value not in (None, "") else default


def dump(path: Path, value: Any) -> None:
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(json.dumps(value, ensure_ascii=False, indent=2), encoding="utf-8")


def api_result(status: str, **extra: Any) -> dict[str, Any]:
    value = {"status": status, "generatedAt": datetime.now(timezone.utc).isoformat(),
             "database": env("RUOYI_DB_NAME", "heritage_ruoyi"),
             "baseUrl": env("RUOYI_ADMIN_BASE_URL", "http://localhost:48080")}
    value.update(extra)
    return value


class Admin:
    def __init__(self, base: str, username: str, password: str):
        self.base = base.rstrip("/")
        self.http = requests.Session()
        response = self.http.post(f"{self.base}/admin-api/system/auth/login",
                                  json={"username": username, "password": password}, timeout=30)
        body = response.json()
        if response.status_code >= 400 or body.get("code") != 0:
            raise SeedBlocked(f"管理员登录失败: code={body.get('code')} msg={body.get('msg')}")
        token = (body.get("data") or {}).get("accessToken")
        if not token:
            raise SeedBlocked("管理员登录响应缺少 accessToken")
        self.http.headers.update({"Authorization": f"Bearer {token}"})

    def call(self, method: str, path: str, **kwargs: Any) -> Any:
        response = self.http.request(method, f"{self.base}{path}", timeout=60, **kwargs)
        try:
            body = response.json()
        except ValueError as exc:
            raise SeedBlocked(f"API 非 JSON: {method} {path} HTTP {response.status_code}") from exc
        if response.status_code >= 400 or body.get("code") != 0:
            raise SeedBlocked(f"API 失败: {method} {path} code={body.get('code')} msg={body.get('msg')}")
        return body.get("data")


def mysql_read(sql: str) -> list[list[str]]:
    password = env("RUOYI_DB_PASSWORD")
    if password is None:
        raise SeedBlocked("请设置 RUOYI_DB_PASSWORD；脚本只读查询需要数据库凭据")
    command = ["mysql", "--batch", "--raw", "--skip-column-names", "-h", env("RUOYI_DB_HOST", "127.0.0.1"),
               "-P", env("RUOYI_DB_PORT", "3306"), "-u", env("RUOYI_DB_USERNAME", "root"),
               env("RUOYI_DB_NAME", "heritage_ruoyi"), "-e", sql]
    child_env = os.environ.copy()
    child_env["MYSQL_PWD"] = password
    completed = subprocess.run(command, capture_output=True, text=True, encoding="utf-8", errors="replace", env=child_env)
    if completed.returncode:
        raise SeedBlocked(f"只读数据库查询失败: {completed.stderr.strip()}")
    return [line.split("\t") for line in completed.stdout.splitlines() if line]


def categories(admin: Admin) -> tuple[list[Category], dict[int, list[Category]]]:
    rows = admin.call("GET", "/admin-api/product/category/list", params={"status": 0}) or []
    all_rows = [Category(int(x["id"]), int(x.get("parentId") or 0), x["name"], int(x.get("status", 0)))
                for x in rows if int(x.get("status", 0)) == 0]
    tops = [x for x in all_rows if x.parent_id == 0]
    leaves: dict[int, list[Category]] = {}
    for x in all_rows:
        if x.parent_id:
            leaves.setdefault(x.parent_id, []).append(x)
    if len(tops) != 6:
        raise SeedBlocked(f"启用一级分类为 {len(tops)} 个而非 6 个: {[x.name for x in tops]}", len(tops))
    missing = [x.name for x in tops if not leaves.get(x.id)]
    if missing:
        raise SeedBlocked(f"一级分类没有启用叶子分类: {missing}", len(tops))
    return tops, leaves


def make_category_image(name: str, index: int) -> Path:
    """Create a small stable local category image before uploading it."""
    IMAGES.mkdir(parents=True, exist_ok=True)
    palettes = [(215, 226, 213), (222, 216, 194), (208, 221, 226),
                (220, 226, 204), (227, 213, 211), (232, 216, 187)]
    base = palettes[index % len(palettes)]
    image = Image.new("RGB", (800, 500), base)
    draw = ImageDraw.Draw(image)
    accent = tuple(max(0, c - 48) for c in base)
    draw.rounded_rectangle((24, 24, 776, 476), radius=36,
                           outline=tuple(min(255, c + 20) for c in base), width=8)
    for radius in (80, 135, 190):
        draw.ellipse((400 - radius, 250 - radius, 400 + radius, 250 + radius), outline=accent, width=7)
    draw.text((58, 54), "非遗分类", fill=accent, font=image_font(34))
    draw.text((58, 390), name, fill=accent, font=image_font(42))
    path = IMAGES / f"category-{index + 1:02d}.png"
    image.save(path, format="PNG", optimize=True)
    return path


def ensure_fixed_categories(admin: Admin) -> None:
    """Idempotently create the six confirmed roots and their leaf categories."""
    rows = admin.call("GET", "/admin-api/product/category/list", params={"status": 0}) or []
    by_parent_name = {(int(x.get("parentId") or 0), x["name"]): x for x in rows if int(x.get("status", 0)) == 0}
    top_items: dict[str, dict[str, Any]] = {}
    for index, (top_name, leaf_names) in enumerate(FIXED_CATEGORIES.items()):
        top = by_parent_name.get((0, top_name))
        if not top:
            image_url = upload(admin, make_category_image(top_name, index), f"category-{index + 1:02d}")
            top_id = int(admin.call("POST", "/admin-api/product/category/create", json={
                "parentId": 0, "name": top_name, "picUrl": image_url, "sort": index + 1,
                "status": 0, "description": "平台固定非遗商品一级分类"}))
            top = {"id": top_id, "parentId": 0, "name": top_name, "picUrl": image_url, "status": 0}
        top_items[top_name] = top
        for leaf_index, leaf_name in enumerate(leaf_names):
            if (int(top["id"]), leaf_name) in by_parent_name:
                continue
            # A valid uploaded root image is sufficient for the required category picUrl;
            # leaf products still receive their own distinct product images later.
            image_url = top.get("picUrl")
            if not image_url:
                image_url = upload(admin, make_category_image(f"{top_name}-{leaf_name}", index),
                                   f"category-{index + 1:02d}-{leaf_index + 1:02d}")
            leaf_id = int(admin.call("POST", "/admin-api/product/category/create", json={
                "parentId": int(top["id"]), "name": leaf_name, "picUrl": image_url,
                "sort": leaf_index + 1, "status": 0, "description": f"{top_name}叶子分类"}))
            by_parent_name[(int(top["id"]), leaf_name)] = {"id": leaf_id, "parentId": top["id"],
                                                            "name": leaf_name, "status": 0}
    final_rows = admin.call("GET", "/admin-api/product/category/list", params={"status": 0}) or []
    final_tops = {x["name"] for x in final_rows if int(x.get("parentId") or 0) == 0 and int(x.get("status", 0)) == 0}
    if set(FIXED_CATEGORIES) - final_tops:
        raise SeedBlocked(f"固定一级分类创建后仍缺失: {sorted(set(FIXED_CATEGORIES) - final_tops)}")


def disable_legacy_roots(admin: Admin) -> None:
    """Keep legacy taxonomy/data, but remove it from the formal enabled tree."""
    rows = admin.call("GET", "/admin-api/product/category/list", params={}) or []
    fallback_pic = next((row.get("picUrl") for row in rows
                         if row.get("name") in FIXED_CATEGORIES and row.get("picUrl")),
                        "/static/placeholder.png")
    for row in rows:
        if row.get("name") not in LEGACY_ROOT_NAMES and not any(
                row.get("parentId") == root.get("id") for root in rows if root.get("name") in LEGACY_ROOT_NAMES):
            continue
        if int(row.get("status", 0)) != 0:
            continue
        admin.call("PUT", "/admin-api/product/category/update", json={
            "id": int(row["id"]), "parentId": int(row.get("parentId") or 0), "name": row["name"],
            "picUrl": row.get("picUrl") or fallback_pic, "sort": int(row.get("sort") or 0),
            "status": 1, "description": row.get("description") or "旧测试分类，保留数据但不作为正式分类"})


def merchants() -> list[Merchant]:
    rows = mysql_read("SELECT m.id,m.merchant_no,m.name,s.id,s.name "
                      "FROM marketplace_merchant m JOIN marketplace_shop s ON s.merchant_id=m.id "
                      "WHERE m.deleted=0 AND m.status=0 AND s.deleted=0 AND s.status=0 "
                      "ORDER BY m.merchant_no,s.id")
    result = [Merchant(int(x[0]), x[1], x[2], int(x[3]), x[4]) for x in rows]
    if not result:
        raise SeedBlocked("没有 enabled Merchant + Shop")
    preferred = {"DEV_TEST_MERCHANT_A": 0, "DEV_TEST_MERCHANT_B": 1}
    return sorted(result, key=lambda x: (preferred.get(x.merchant_no, 2), x.merchant_no, x.shop_id))


def delivery_template() -> int:
    rows = mysql_read("SELECT id FROM trade_delivery_express_template "
                      "WHERE name='全国包邮' AND deleted=0 ORDER BY id LIMIT 1")
    if not rows:
        raise SeedBlocked("没有全国包邮配送模板，拒绝使用 deliveryTemplateId=0")
    return int(rows[0][0])


def markers() -> dict[str, int]:
    rows = mysql_read("SELECT bar_code,spu_id FROM product_sku "
                      "WHERE deleted=0 AND bar_code LIKE 'DEV\\_HERITAGE\\_%'")
    return {x[0]: int(x[1]) for x in rows if x and x[0] and x[1]}


def existing_seed_coverage() -> dict[str, int]:
    rows = mysql_read(
        "SELECT parent.name,COUNT(DISTINCT s.id) "
        "FROM product_spu s "
        "JOIN product_category leaf ON leaf.id=s.category_id AND leaf.deleted=0 "
        "JOIN product_category parent ON parent.id=leaf.parent_id AND parent.deleted=0 "
        "JOIN product_sku sk ON sk.spu_id=s.id AND sk.deleted=0 "
        "WHERE s.deleted=0 AND sk.bar_code LIKE 'DEV\\_HERITAGE\\_%' "
        "GROUP BY parent.id,parent.name"
    )
    return {row[0]: int(row[1]) for row in rows}


THEMES = [
    (("手工", "工艺", "陶瓷", "刺绣", "编织", "团扇"),
     ["宋韵手作团扇", "青瓷茶席摆件", "云纹手工刺绣香囊", "竹编收纳篮", "素雅陶瓷花器", "手绘山水团扇", "匠心木作镇纸", "缂丝纹样挂饰", "竹影编织果篮", "手作茶器小礼盒"], (214, 225, 215)),
    (("文创", "摆件", "用品", "礼盒", "配饰"),
     ["云水纹陶瓷书签", "宋式案头香器", "山水纹手账本", "非遗纹样礼盒", "青绿瓷片杯垫", "窗花纸艺灯罩", "古韵印章收纳盒", "东方纹样明信片", "博物纹样丝巾扣", "雅集文具套装"], (225, 220, 202)),
    (("服饰", "服装", "围巾", "包袋", "饰品"),
     ["蓝染真丝方巾", "云锦纹样披肩", "宋锦手提包", "绣花日常围巾", "蓝印花布斜挎包", "手工盘扣胸针", "桑蚕丝发饰", "云纹织锦腰带", "蜀绣轻薄披巾", "素色手作布包"], (205, 218, 224)),
    (("食品", "糕点", "特产", "茶饮", "茶"),
     ["陈皮桂花糕点礼盒", "山野乌龙茶礼盒", "古法红糖酥", "桂花米酿风物礼", "手作花生酥", "高山云雾茶", "枣香软糕礼盒", "桑叶茶伴手礼", "椒盐酥点心盒", "地方风物茶点集"], (230, 213, 185)),
    (("康养", "香", "香囊", "养生", "生活"),
     ["艾草安睡香囊", "沉香木质香牌", "草本舒缓茶包", "桂花香氛挂饰", "手作香席套装", "艾草暖意抱枕", "古法香丸礼盒", "花草入梦枕包", "竹香清润手串", "东方香事体验包"], (214, 224, 204)),
    (("民俗", "演艺", "体验", "节庆", "地方"),
     ["节庆灯彩装饰套组", "民俗纹样挂旗", "手作皮影小剧场", "节令窗花礼盒", "传统乐器摆件", "乡土年画装饰画", "民俗纸艺灯笼", "节庆鼓乐体验包", "地方戏曲脸谱摆件", "古韵礼俗桌面屏风"], (224, 208, 205)),
    (("戏曲", "剧", "脸谱"),
     ["戏曲脸谱摆件", "国风戏曲书签", "戏曲人物冰箱贴", "戏曲元素胸针", "戏曲文创礼盒", "水袖纹样手账", "戏曲人物折扇", "梨园唱词书签", "戏曲纹样丝巾扣", "戏韵雅集礼盒"], (226, 211, 203)),
]


def theme(name: str, index: int):
    if name in FIXED_THEME_INDEX:
        return THEMES[FIXED_THEME_INDEX[name]]
    return next((x for x in THEMES if any(t in name for t in x[0])), THEMES[index % len(THEMES)])


def slug(value: str) -> str:
    if value in CATEGORY_SLUGS:
        return CATEGORY_SLUGS[value]
    return re.sub(r"[^A-Za-z0-9]+", "_", value).strip("_").upper() or "CATEGORY"


def plan(tops: list[Category], leaf_map: dict[int, list[Category]]) -> list[dict[str, Any]]:
    result = []
    for top_index, top in enumerate(tops):
        names = theme(top.name, top_index)[1]
        for i in range(10):
            result.append({"seedKey": f"{MARKER}{slug(top.name)}_{i + 1:03d}", "name": names[i],
                           "topCategoryName": top.name, "categoryName": leaf_map[top.id][i % len(leaf_map[top.id])].name,
                           "categoryId": leaf_map[top.id][i % len(leaf_map[top.id])].id,
                           "specType": (i % 5) < 2, "templateIndex": i})
    return result


def write_plan(products: list[dict[str, Any]], tops: list[Category], reason: str | None = None) -> None:
    dump(SEED_JSON, {"version": 1, "environment": "local/dev", "markerPrefix": MARKER, "plannedCount": 60,
                     "actualTopCategoryCount": len(tops), "blockedReason": reason, "products": products})


def image_font(size: int):
    for path in (Path(os.environ.get("WINDIR", "C:/Windows")) / "Fonts" / "msyh.ttc",
                 Path(os.environ.get("WINDIR", "C:/Windows")) / "Fonts" / "simhei.ttf"):
        if path.exists():
            return ImageFont.truetype(str(path), size)
    return ImageFont.load_default()


def make_image(product: dict[str, Any], index: int) -> Path:
    IMAGES.mkdir(parents=True, exist_ok=True)
    base = theme(product["topCategoryName"], index)[2]
    image = Image.new("RGB", (800, 800), base)
    draw = ImageDraw.Draw(image)
    accent = tuple(max(0, c - 45) for c in base)
    draw.rounded_rectangle((28, 28, 772, 772), radius=42, outline=tuple(min(255, c + 24) for c in base), width=8)
    motif = index % 4
    if motif == 0:
        for step in range(6):
            x = 130 + step * 105
            draw.arc((x - 80, 220, x + 80, 520), 180, 360, fill=accent, width=12)
    elif motif == 1:
        draw.ellipse((220, 190, 580, 570), outline=accent, width=14)
        draw.line((220, 380, 580, 380), fill=accent, width=10)
        draw.line((400, 190, 400, 570), fill=accent, width=10)
    elif motif == 2:
        draw.polygon([(400, 150), (600, 310), (530, 590), (270, 590), (200, 310)], outline=accent)
    else:
        for radius in (90, 150, 210):
            draw.ellipse((400 - radius, 400 - radius, 400 + radius, 400 + radius), outline=accent, width=8)
    draw.text((54, 62), "非遗好物", fill=accent, font=image_font(34))
    draw.text((54, 700), product["name"], fill=accent, font=image_font(28))
    path = IMAGES / f"{product['seedKey'].lower()}.png"
    image.save(path, format="PNG", optimize=True)
    return path


def property_values(admin: Admin, cache: dict[str, Any], name: str, values: list[str]) -> dict[str, Any]:
    if name not in cache:
        rows = admin.call("GET", "/admin-api/product/property/simple-list") or []
        found = next((x for x in rows if x.get("name") == name), None)
        pid = int(found["id"]) if found else int(admin.call("POST", "/admin-api/product/property/create",
                                                               json={"name": name, "remark": "本地非遗种子数据"}))
        cache[name] = {"id": pid, "values": {}}
    prop = cache[name]
    rows = admin.call("GET", "/admin-api/product/property/value/simple-list", params={"propertyId": prop["id"]}) or []
    existing = {x["name"]: int(x["id"]) for x in rows}
    for value in values:
        if value not in existing:
            existing[value] = int(admin.call("POST", "/admin-api/product/property/value/create",
                                               json={"propertyId": prop["id"], "name": value, "remark": "本地非遗种子数据"}))
    prop["values"] = existing
    return prop


def sku_payload(admin: Admin, product: dict[str, Any], cache: dict[str, Any]) -> list[dict[str, Any]]:
    base = 1900 + (product["templateIndex"] % 7) * 1300
    if not product["specType"]:
        return [{"name": product["name"], "price": base, "marketPrice": base + 1200,
                 "costPrice": max(1, base - 600),
                 "stock": 40 + (product["templateIndex"] * 7) % 161}]
    patterns = [[("规格", ["日常款", "礼盒款"]), ("容量", ["300ml", "450ml"])],
                [("包装", ["简装", "雅盒装"]), ("份量", ["100g", "250g"])],
                [("工艺", ["手工绘制", "匠心编织", "手工雕刻"])],
                [("套装", ["单件", "双件", "四件"])]]
    dimensions = patterns[product["templateIndex"] % len(patterns)]
    resolved = [(name, property_values(admin, cache, name, values)) for name, values in dimensions]
    choices = list(itertools.product(*(values for _, values in dimensions)))
    result = []
    for i, combo in enumerate(choices):
        props = [{"propertyId": prop["id"], "propertyName": name, "valueId": prop["values"][value], "valueName": value}
                 for (name, prop), value in zip(resolved, combo)]
        result.append({"name": " · ".join(combo), "price": base + i * 500,
                       "marketPrice": base + i * 500 + 1200,
                       "costPrice": max(1, base + i * 500 - 600),
                       "stock": 20 + ((product["templateIndex"] + i) * 9) % 81, "properties": props})
    return result


def upload(admin: Admin, image: Path, marker: str) -> str:
    with image.open("rb") as handle:
        value = admin.call("POST", "/admin-api/infra/file/upload",
                           data={"directory": f"heritage-seed/{marker.lower()}"},
                           files={"file": (image.name, handle, "image/png")})
    if not isinstance(value, str) or not value:
        raise SeedBlocked(f"图片上传返回空 URL: {image.name}")
    return value


def create(admin: Admin, products: list[dict[str, Any]], merchant_rows: list[Merchant], delivery_id: int,
           existing: dict[str, int], coverage: dict[str, int], dry_run: bool) -> tuple[list[dict[str, Any]], list[dict[str, Any]]]:
    good, bad, cache = [], [], {}
    for index, product in enumerate(products):
        existing_spu_id = existing.get(f"{product['seedKey']}_01")
        if existing_spu_id:
            # A previous run may have created the SPU before its Merchant
            # relation was available. Reconcile it through the real API rather
            # than creating a duplicate product or writing SQL directly.
            if dry_run:
                good.append({**product, "status": "SKIPPED_EXISTING", "spuId": existing_spu_id})
                continue
            try:
                merchant = merchant_rows[index % len(merchant_rows)]
                admin.call("PUT", "/admin-api/marketplace/product-relation/save",
                           json={"spuId": existing_spu_id, "merchantId": merchant.id})
                relation = admin.call("GET", "/admin-api/marketplace/product-relation/get-by-spu",
                                      params={"spuId": existing_spu_id}) or {}
                detail = admin.call("GET", "/admin-api/product/spu/get-detail",
                                    params={"id": existing_spu_id}) or {}
                if int(relation.get("merchantId", -1)) != merchant.id:
                    raise SeedBlocked(f"SPU {existing_spu_id} Merchant 关系校验失败")
                good.append({**product, "status": "RECONCILED_EXISTING", "spuId": existing_spu_id,
                             "merchantId": merchant.id, "merchantName": merchant.name,
                             "shopId": merchant.shop_id, "shopName": merchant.shop_name,
                             "skuCount": len(detail.get("skus") or []),
                             "stock": int(detail.get("stock") or 0), "picUrl": detail.get("picUrl")})
            except Exception as exc:
                bad.append({**product, "status": "FAILED", "error": str(exc), "spuId": existing_spu_id})
            continue
        # The first interrupted run already created six single-SKU items per
        # fixed category.  Preserve those rows and fill the remaining four
        # slots with the multi-SKU products on the next run.
        if not product["specType"] and coverage.get(product["topCategoryName"], 0) >= 6:
            good.append({**product, "status": "SKIPPED_EXISTING_COVERAGE"})
            continue
        try:
            local_image = make_image(product, index)
            image_url = f"LOCAL_ONLY:{local_image.relative_to(ROOT).as_posix()}" if dry_run else upload(admin, local_image, product["seedKey"])
            skus = sku_payload(admin, product, cache)
            payload = {"name": product["name"], "keyword": f"{product['categoryName']} 非遗生活方式",
                       "introduction": f"以{product['categoryName']}为灵感的手作好物，适合日常使用与雅致赠礼。",
                       "description": "<h2>工艺特色</h2><p>保留传统手作的细节与温度，以克制设计融入当代生活。</p>"
                                      "<h2>使用与保养</h2><p>请按材质说明轻柔使用，置于干燥通风处保存。</p>",
                       "categoryId": product["categoryId"], "picUrl": image_url, "sliderPicUrls": [image_url],
                       "sort": 1000 - index, "specType": product["specType"], "deliveryTypes": [1],
                       "deliveryTemplateId": delivery_id, "giveIntegral": 0, "subCommissionType": False,
                       "virtualSalesCount": 0, "salesCount": 0, "browseCount": 0,
                       "skus": [{**sku, "picUrl": image_url, "barCode": f"{product['seedKey']}_{i + 1:02d}"}
                                for i, sku in enumerate(skus)]}
            if dry_run:
                good.append({**product, "status": "PLANNED", "skuCount": len(skus), "stock": sum(x["stock"] for x in skus)})
                continue
            spu_id = int(admin.call("POST", "/admin-api/product/spu/create", json=payload))
            merchant = merchant_rows[index % len(merchant_rows)]
            admin.call("PUT", "/admin-api/marketplace/product-relation/save",
                       json={"spuId": spu_id, "merchantId": merchant.id})
            relation = admin.call("GET", "/admin-api/marketplace/product-relation/get-by-spu", params={"spuId": spu_id}) or {}
            detail = admin.call("GET", "/admin-api/product/spu/get-detail", params={"id": spu_id}) or {}
            actual_skus = detail.get("skus") or []
            expected_stock = sum(int(x["stock"]) for x in skus)
            if int(relation.get("merchantId", -1)) != merchant.id or len(actual_skus) != len(skus) or int(detail.get("stock") or 0) != expected_stock:
                raise SeedBlocked(f"SPU {spu_id} 创建后验收失败")
            good.append({**product, "status": "CREATED", "spuId": spu_id, "merchantId": merchant.id,
                         "merchantName": merchant.name, "shopId": merchant.shop_id, "shopName": merchant.shop_name,
                         "skuCount": len(actual_skus), "stock": int(detail["stock"]), "picUrl": detail.get("picUrl")})
        except Exception as exc:
            bad.append({**product, "status": "FAILED", "error": str(exc)})
    return good, bad


def repair_duplicate_images(admin: Admin, tops: list[Category], dry_run: bool) -> int:
    """Give legacy rows from the interrupted first run distinct local images.

    The first run used a category-level marker, so six products shared one
    uploaded image.  Keep those products and update only their image fields via
    the normal SPU update API; do not touch rows whose image is already unique.
    """
    top_ids = ",".join(str(x.id) for x in tops)
    rows = mysql_read(
        "SELECT s.id,s.pic_url "
        "FROM product_spu s "
        "JOIN product_category leaf ON leaf.id=s.category_id AND leaf.deleted=0 "
        "JOIN product_category top ON top.id=leaf.parent_id AND top.deleted=0 "
        f"WHERE s.deleted=0 AND top.id IN ({top_ids}) "
        "AND EXISTS (SELECT 1 FROM product_sku sk WHERE sk.spu_id=s.id "
        "AND sk.deleted=0 AND sk.bar_code LIKE 'DEV\\_HERITAGE\\_%')"
    )
    counts: dict[str, int] = {}
    for row in rows:
        counts[row[1] or ""] = counts.get(row[1] or "", 0) + 1
    duplicate_urls = {url for url, count in counts.items() if url and count > 1}
    if not duplicate_urls:
        return 0
    repaired = 0
    for row in rows:
        spu_id, old_url = int(row[0]), row[1] or ""
        if old_url not in duplicate_urls:
            continue
        detail = admin.call("GET", "/admin-api/product/spu/get-detail", params={"id": spu_id}) or {}
        if not detail:
            continue
        product = {"seedKey": f"REPAIRED_SPU_{spu_id}", "name": detail.get("name") or f"非遗商品 {spu_id}",
                   "topCategoryName": next((x.name for x in tops if x.id == int(detail.get("categoryId") or 0)),
                                            tops[0].name), "templateIndex": spu_id}
        image = make_image(product, spu_id)
        image_url = f"LOCAL_ONLY:{image.relative_to(ROOT).as_posix()}" if dry_run else upload(admin, image, f"repaired-spu-{spu_id}")
        if dry_run:
            repaired += 1
            continue
        sku_payloads = []
        for sku in detail.get("skus") or []:
            price = int(sku.get("price") or detail.get("price") or 1)
            sku_payloads.append({
                "name": sku.get("name") or detail.get("name") or "非遗商品",
                "price": price,
                "marketPrice": int(sku.get("marketPrice") if sku.get("marketPrice") is not None else price),
                "costPrice": int(sku.get("costPrice") if sku.get("costPrice") is not None else max(1, price - 600)),
                "barCode": sku.get("barCode"), "picUrl": image_url,
                "stock": int(sku.get("stock") or 0), "weight": sku.get("weight"), "volume": sku.get("volume"),
                "firstBrokeragePrice": sku.get("firstBrokeragePrice"),
                "secondBrokeragePrice": sku.get("secondBrokeragePrice"),
                "properties": sku.get("properties") or []
            })
        payload = {"id": spu_id, "name": detail.get("name"), "keyword": detail.get("keyword") or detail.get("name"),
                   "introduction": detail.get("introduction") or detail.get("name"),
                   "description": detail.get("description") or detail.get("name"),
                   "categoryId": detail.get("categoryId"), "brandId": detail.get("brandId"),
                   "picUrl": image_url, "sliderPicUrls": [image_url], "sort": detail.get("sort") or 0,
                   "specType": bool(detail.get("specType")), "deliveryTypes": detail.get("deliveryTypes") or [1],
                   "deliveryTemplateId": detail.get("deliveryTemplateId"), "giveIntegral": detail.get("giveIntegral") or 0,
                   "subCommissionType": bool(detail.get("subCommissionType")),
                   "virtualSalesCount": detail.get("virtualSalesCount") or 0,
                   "salesCount": detail.get("salesCount") or 0, "browseCount": detail.get("browseCount") or 0,
                   "skus": sku_payloads}
        admin.call("PUT", "/admin-api/product/spu/update", json=payload)
        repaired += 1
    return repaired


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("--plan-only", action="store_true", help="仅生成清单和本地图像，不写入 API")
    args = parser.parse_args()
    try:
        password = env("RUOYI_ADMIN_PASSWORD")
        if not password:
            raise SeedBlocked("请设置 RUOYI_ADMIN_PASSWORD；不在脚本中保存密码")
        admin = Admin(env("RUOYI_ADMIN_BASE_URL", "http://localhost:48080"),
                      env("RUOYI_ADMIN_USERNAME", "heritageadmintest"), password)
        ensure_fixed_categories(admin)
        disable_legacy_roots(admin)
        tops, leaf_map = categories(admin)
        products = plan(tops, leaf_map)
        write_plan(products, tops)
        merchant_rows = merchants()
        delivery_id = delivery_template()
        good, bad = create(admin, products, merchant_rows, delivery_id, markers(), existing_seed_coverage(), args.plan_only)
        repaired_images = repair_duplicate_images(admin, tops, args.plan_only) if not bad else 0
        status = "PLANNED" if args.plan_only else ("SUCCESS" if not bad else "PARTIAL")
        dump(RESULT_JSON, api_result(status, topCategories=[asdict(x) for x in tops],
                                     merchants=[asdict(x) for x in merchant_rows], deliveryTemplateId=delivery_id,
                                     plannedCount=len(products), successCount=len(good), failureCount=len(bad),
                                     repairedImageCount=repaired_images,
                                     successes=good, failures=bad))
        print(json.dumps({"status": status, "planned": len(products), "success": len(good), "failure": len(bad)}, ensure_ascii=False))
        return 0 if not bad else 2
    except SeedBlocked as exc:
        reason = str(exc)
        dump(SEED_JSON, {"version": 1, "environment": "local/dev", "markerPrefix": MARKER, "plannedCount": 60,
                         "actualTopCategoryCount": exc.category_count, "blockedReason": reason, "products": []})
        dump(RESULT_JSON, api_result("BLOCKED", actualTopCategoryCount=exc.category_count,
                                    blockedReason=reason, writesPerformed=False))
        print(f"SEED_BLOCKED: {reason}", file=sys.stderr)
        return 3


if __name__ == "__main__":
    raise SystemExit(main())
