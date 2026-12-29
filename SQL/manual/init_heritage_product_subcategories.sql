-- Non-heritage Mall product categories: idempotent leaf-category initialization.
-- Scope: only adds second-level categories under the canonical, referenced roots (the lowest id per name).
-- It never deletes categories and never changes product_spu.category_id.
SET NAMES utf8mb4;

INSERT INTO product_category (parent_id, name, pic_url, sort, status, creator, updater, tenant_id)
SELECT p.id, '团扇', '', 10, 0, 'manual-init', 'manual-init', 0
FROM product_category p
WHERE p.id = (SELECT MIN(id) FROM product_category WHERE parent_id = 0 AND name = '非遗手工艺品' AND deleted = b'0')
  AND NOT EXISTS (SELECT 1 FROM product_category c WHERE c.parent_id = p.id AND c.name = '团扇' AND c.deleted = b'0');

INSERT INTO product_category (parent_id, name, pic_url, sort, status, creator, updater, tenant_id)
SELECT p.id, '刺绣', '', 20, 0, 'manual-init', 'manual-init', 0
FROM product_category p
WHERE p.id = (SELECT MIN(id) FROM product_category WHERE parent_id = 0 AND name = '非遗手工艺品' AND deleted = b'0')
  AND NOT EXISTS (SELECT 1 FROM product_category c WHERE c.parent_id = p.id AND c.name = '刺绣' AND c.deleted = b'0');

INSERT INTO product_category (parent_id, name, pic_url, sort, status, creator, updater, tenant_id)
SELECT p.id, '陶瓷', '', 30, 0, 'manual-init', 'manual-init', 0
FROM product_category p
WHERE p.id = (SELECT MIN(id) FROM product_category WHERE parent_id = 0 AND name = '非遗手工艺品' AND deleted = b'0')
  AND NOT EXISTS (SELECT 1 FROM product_category c WHERE c.parent_id = p.id AND c.name = '陶瓷' AND c.deleted = b'0');

INSERT INTO product_category (parent_id, name, pic_url, sort, status, creator, updater, tenant_id)
SELECT p.id, '编织', '', 40, 0, 'manual-init', 'manual-init', 0
FROM product_category p
WHERE p.id = (SELECT MIN(id) FROM product_category WHERE parent_id = 0 AND name = '非遗手工艺品' AND deleted = b'0')
  AND NOT EXISTS (SELECT 1 FROM product_category c WHERE c.parent_id = p.id AND c.name = '编织' AND c.deleted = b'0');

INSERT INTO product_category (parent_id, name, pic_url, sort, status, creator, updater, tenant_id)
SELECT p.id, '文创摆件', '', 10, 0, 'manual-init', 'manual-init', 0
FROM product_category p
WHERE p.id = (SELECT MIN(id) FROM product_category WHERE parent_id = 0 AND name = '非遗文创' AND deleted = b'0')
  AND NOT EXISTS (SELECT 1 FROM product_category c WHERE c.parent_id = p.id AND c.name = '文创摆件' AND c.deleted = b'0');

INSERT INTO product_category (parent_id, name, pic_url, sort, status, creator, updater, tenant_id)
SELECT p.id, '文创礼盒', '', 20, 0, 'manual-init', 'manual-init', 0
FROM product_category p
WHERE p.id = (SELECT MIN(id) FROM product_category WHERE parent_id = 0 AND name = '非遗文创' AND deleted = b'0')
  AND NOT EXISTS (SELECT 1 FROM product_category c WHERE c.parent_id = p.id AND c.name = '文创礼盒' AND c.deleted = b'0');

INSERT INTO product_category (parent_id, name, pic_url, sort, status, creator, updater, tenant_id)
SELECT p.id, '文创用品', '', 30, 0, 'manual-init', 'manual-init', 0
FROM product_category p
WHERE p.id = (SELECT MIN(id) FROM product_category WHERE parent_id = 0 AND name = '非遗文创' AND deleted = b'0')
  AND NOT EXISTS (SELECT 1 FROM product_category c WHERE c.parent_id = p.id AND c.name = '文创用品' AND c.deleted = b'0');

INSERT INTO product_category (parent_id, name, pic_url, sort, status, creator, updater, tenant_id)
SELECT p.id, '文创配饰', '', 40, 0, 'manual-init', 'manual-init', 0
FROM product_category p
WHERE p.id = (SELECT MIN(id) FROM product_category WHERE parent_id = 0 AND name = '非遗文创' AND deleted = b'0')
  AND NOT EXISTS (SELECT 1 FROM product_category c WHERE c.parent_id = p.id AND c.name = '文创配饰' AND c.deleted = b'0');

INSERT INTO product_category (parent_id, name, pic_url, sort, status, creator, updater, tenant_id)
SELECT p.id, '服装', '', 10, 0, 'manual-init', 'manual-init', 0
FROM product_category p
WHERE p.id = (SELECT MIN(id) FROM product_category WHERE parent_id = 0 AND name = '非遗服饰' AND deleted = b'0')
  AND NOT EXISTS (SELECT 1 FROM product_category c WHERE c.parent_id = p.id AND c.name = '服装' AND c.deleted = b'0');

INSERT INTO product_category (parent_id, name, pic_url, sort, status, creator, updater, tenant_id)
SELECT p.id, '围巾', '', 20, 0, 'manual-init', 'manual-init', 0
FROM product_category p
WHERE p.id = (SELECT MIN(id) FROM product_category WHERE parent_id = 0 AND name = '非遗服饰' AND deleted = b'0')
  AND NOT EXISTS (SELECT 1 FROM product_category c WHERE c.parent_id = p.id AND c.name = '围巾' AND c.deleted = b'0');

INSERT INTO product_category (parent_id, name, pic_url, sort, status, creator, updater, tenant_id)
SELECT p.id, '包袋', '', 30, 0, 'manual-init', 'manual-init', 0
FROM product_category p
WHERE p.id = (SELECT MIN(id) FROM product_category WHERE parent_id = 0 AND name = '非遗服饰' AND deleted = b'0')
  AND NOT EXISTS (SELECT 1 FROM product_category c WHERE c.parent_id = p.id AND c.name = '包袋' AND c.deleted = b'0');

INSERT INTO product_category (parent_id, name, pic_url, sort, status, creator, updater, tenant_id)
SELECT p.id, '饰品', '', 40, 0, 'manual-init', 'manual-init', 0
FROM product_category p
WHERE p.id = (SELECT MIN(id) FROM product_category WHERE parent_id = 0 AND name = '非遗服饰' AND deleted = b'0')
  AND NOT EXISTS (SELECT 1 FROM product_category c WHERE c.parent_id = p.id AND c.name = '饰品' AND c.deleted = b'0');

INSERT INTO product_category (parent_id, name, pic_url, sort, status, creator, updater, tenant_id)
SELECT p.id, '茶饮', '', 10, 0, 'manual-init', 'manual-init', 0
FROM product_category p
WHERE p.id = (SELECT MIN(id) FROM product_category WHERE parent_id = 0 AND name = '非遗食品' AND deleted = b'0')
  AND NOT EXISTS (SELECT 1 FROM product_category c WHERE c.parent_id = p.id AND c.name = '茶饮' AND c.deleted = b'0');

INSERT INTO product_category (parent_id, name, pic_url, sort, status, creator, updater, tenant_id)
SELECT p.id, '糕点', '', 20, 0, 'manual-init', 'manual-init', 0
FROM product_category p
WHERE p.id = (SELECT MIN(id) FROM product_category WHERE parent_id = 0 AND name = '非遗食品' AND deleted = b'0')
  AND NOT EXISTS (SELECT 1 FROM product_category c WHERE c.parent_id = p.id AND c.name = '糕点' AND c.deleted = b'0');

INSERT INTO product_category (parent_id, name, pic_url, sort, status, creator, updater, tenant_id)
SELECT p.id, '地方特产', '', 30, 0, 'manual-init', 'manual-init', 0
FROM product_category p
WHERE p.id = (SELECT MIN(id) FROM product_category WHERE parent_id = 0 AND name = '非遗食品' AND deleted = b'0')
  AND NOT EXISTS (SELECT 1 FROM product_category c WHERE c.parent_id = p.id AND c.name = '地方特产' AND c.deleted = b'0');

INSERT INTO product_category (parent_id, name, pic_url, sort, status, creator, updater, tenant_id)
SELECT p.id, '食品礼盒', '', 40, 0, 'manual-init', 'manual-init', 0
FROM product_category p
WHERE p.id = (SELECT MIN(id) FROM product_category WHERE parent_id = 0 AND name = '非遗食品' AND deleted = b'0')
  AND NOT EXISTS (SELECT 1 FROM product_category c WHERE c.parent_id = p.id AND c.name = '食品礼盒' AND c.deleted = b'0');

SELECT id, parent_id, name, sort, status
FROM product_category
WHERE parent_id IN (16, 17, 18, 19)
ORDER BY parent_id, sort, id;
