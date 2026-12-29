-- 非遗平台一期后台菜单收口（RuoYi/Yudao 2026.07）
-- 仅调整 system_menu 的必要展示层级，并收口 heritage_admin 的 role-menu 授权。
-- 不删除 system_menu，不修改业务表，不影响 super_admin。
-- 执行前请备份 heritage_ruoyi；本脚本可重复执行。

START TRANSACTION;

-- 一期可见菜单的准确中文名称与最小层级：
-- 商城管理 -> 商户管理 / 商品管理 / 商品分类 / 订单管理
UPDATE system_menu m
JOIN system_menu marketplace ON marketplace.path = '/marketplace'
  AND marketplace.parent_id = 0 AND marketplace.type = 1 AND marketplace.deleted = b'0'
SET m.name = '商城管理', m.sort = 10
WHERE m.id = marketplace.id AND m.deleted = b'0';

UPDATE system_menu m
JOIN system_menu marketplace ON marketplace.path = '/marketplace'
  AND marketplace.parent_id = 0 AND marketplace.type = 1 AND marketplace.deleted = b'0'
SET m.parent_id = marketplace.id, m.name = '商户管理', m.sort = 1
WHERE m.component = 'marketplace/merchant/index' AND m.type = 2 AND m.deleted = b'0';

-- 复用既有 Mall 页面，不复制页面；改为 Marketplace 的直接子菜单以去除多余中间层。
UPDATE system_menu m
JOIN system_menu marketplace ON marketplace.path = '/marketplace'
  AND marketplace.parent_id = 0 AND marketplace.type = 1 AND marketplace.deleted = b'0'
SET m.parent_id = marketplace.id, m.name = '商品管理', m.path = 'product-list', m.sort = 2
WHERE m.component = 'mall/product/spu/index' AND m.type = 2 AND m.deleted = b'0';

UPDATE system_menu m
JOIN system_menu marketplace ON marketplace.path = '/marketplace'
  AND marketplace.parent_id = 0 AND marketplace.type = 1 AND marketplace.deleted = b'0'
SET m.parent_id = marketplace.id, m.name = '商品分类', m.sort = 3
WHERE m.component = 'mall/product/category/index' AND m.type = 2 AND m.deleted = b'0';

UPDATE system_menu m
JOIN system_menu marketplace ON marketplace.path = '/marketplace'
  AND marketplace.parent_id = 0 AND marketplace.type = 1 AND marketplace.deleted = b'0'
SET m.parent_id = marketplace.id, m.name = '订单管理', m.sort = 4
WHERE m.component = 'marketplace/order/index' AND m.type = 2 AND m.deleted = b'0';

UPDATE system_menu m
SET m.name = '系统管理', m.sort = 20
WHERE m.path = '/system' AND m.parent_id = 0 AND m.type = 1 AND m.deleted = b'0';

UPDATE system_menu m
SET m.name = CASE m.component
  WHEN 'system/user/index' THEN '用户管理'
  WHEN 'system/role/index' THEN '角色管理'
  WHEN 'system/menu/index' THEN '菜单管理'
  ELSE m.name
END
WHERE m.component IN ('system/user/index', 'system/role/index', 'system/menu/index')
  AND m.type = 2 AND m.deleted = b'0';

UPDATE system_menu m
SET m.name = '基础设施', m.sort = 30
WHERE m.path = '/infra' AND m.parent_id = 0 AND m.type = 1 AND m.deleted = b'0';

-- 文件页直接隶属“基础设施”，避免“文件管理 -> 文件管理”的重复目录。
UPDATE system_menu m
JOIN system_menu infra ON infra.path = '/infra'
  AND infra.parent_id = 0 AND infra.type = 1 AND infra.deleted = b'0'
SET m.parent_id = infra.id, m.name = '文件管理', m.sort = 1
WHERE m.component = 'infra/file/index' AND m.type = 2 AND m.deleted = b'0';

DROP TEMPORARY TABLE IF EXISTS tmp_heritage_allowed_menu;
CREATE TEMPORARY TABLE tmp_heritage_allowed_menu (
  menu_id BIGINT NOT NULL PRIMARY KEY
) ENGINE = MEMORY;

-- 页面菜单、顶级目录以及页面所需的最小按钮权限。
INSERT IGNORE INTO tmp_heritage_allowed_menu (menu_id)
SELECT m.id
FROM system_menu m
WHERE m.deleted = b'0'
  AND (
    (m.path IN ('/system', '/infra', '/marketplace') AND m.parent_id = 0 AND m.type = 1)
    OR m.component IN (
      'system/user/index', 'system/role/index', 'system/menu/index', 'infra/file/index',
      'marketplace/merchant/index', 'mall/product/spu/index', 'mall/product/category/index',
      'marketplace/order/index'
    )
  );

INSERT IGNORE INTO tmp_heritage_allowed_menu (menu_id)
SELECT action_menu.id
FROM system_menu action_menu
JOIN system_menu page_menu ON page_menu.id = action_menu.parent_id AND page_menu.deleted = b'0'
WHERE action_menu.deleted = b'0'
  AND action_menu.type = 3
  AND (
    (page_menu.component = 'system/user/index' AND action_menu.permission IN (
      'system:user:query', 'system:user:create', 'system:user:update', 'system:user:update-password'
    ))
    OR (page_menu.component = 'system/role/index' AND action_menu.permission IN (
      'system:role:query', 'system:role:create', 'system:role:update',
      'system:permission:assign-role-menu', 'system:permission:assign-user-role'
    ))
    OR (page_menu.component = 'system/menu/index' AND action_menu.permission IN (
      'system:menu:query', 'system:menu:create', 'system:menu:update'
    ))
    OR (page_menu.component = 'infra/file/index' AND action_menu.permission IN (
      'infra:file:query', 'infra:file:delete'
    ))
    OR (page_menu.component = 'marketplace/merchant/index' AND action_menu.permission IN (
      'marketplace:merchant:query', 'marketplace:merchant:create', 'marketplace:merchant:update'
    ))
    OR (page_menu.component = 'mall/product/spu/index' AND action_menu.permission IN (
      'product:spu:query', 'product:spu:create', 'product:spu:update', 'product:spu:delete'
    ))
    OR (page_menu.component = 'mall/product/category/index' AND action_menu.permission IN (
      'product:category:query', 'product:category:create', 'product:category:update', 'product:category:delete'
    ))
    OR (page_menu.component = 'marketplace/order/index' AND action_menu.permission IN (
      'marketplace:order:query', 'marketplace:order:update'
    ))
  );

-- 为 heritage_admin 补齐缺少的必要授权；不假设 role_id，按稳定 role code 查找。
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id)
SELECT r.id, allowed.menu_id, 'system', NOW(), 'system', NOW(), b'0', 0
FROM system_role r
JOIN tmp_heritage_allowed_menu allowed
LEFT JOIN system_role_menu existing ON existing.role_id = r.id
  AND existing.menu_id = allowed.menu_id AND existing.deleted = b'0'
WHERE r.code = 'heritage_admin' AND r.deleted = b'0' AND existing.id IS NULL;

-- 仅移除 heritage_admin 的非一期授权；其他角色（包括 super_admin）完全不受影响。
DELETE rm
FROM system_role_menu rm
JOIN system_role r ON r.id = rm.role_id AND r.deleted = b'0'
LEFT JOIN tmp_heritage_allowed_menu allowed ON allowed.menu_id = rm.menu_id
WHERE r.code = 'heritage_admin' AND rm.deleted = b'0' AND allowed.menu_id IS NULL;

DROP TEMPORARY TABLE IF EXISTS tmp_heritage_allowed_menu;
COMMIT;

-- 只读验收：heritage_admin 登录后应仅返回本脚本保留的菜单树和按钮权限。
SELECT m.id, m.parent_id, m.name, m.type, m.sort, m.path, m.component, m.permission
FROM system_role_menu rm
JOIN system_role r ON r.id = rm.role_id AND r.deleted = b'0'
JOIN system_menu m ON m.id = rm.menu_id AND m.deleted = b'0'
WHERE r.code = 'heritage_admin' AND rm.deleted = b'0'
ORDER BY m.parent_id, m.sort, m.id;
