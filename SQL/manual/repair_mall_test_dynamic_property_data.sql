-- Repair only records created by the Phase-1 local Product form verification
-- after a terminal encoding issue persisted Chinese strings as question marks.
-- No SKU referenced property_id = 4 or value_id = 9 when this script was prepared.
SET NAMES utf8mb4;

UPDATE product_property
SET name = '容量', remark = '本地商品规格联调'
WHERE id = 4 AND name = '??';

INSERT INTO product_property (name, remark, creator, updater, tenant_id)
SELECT '颜色', '本地商品规格联调', 'manual-repair', 'manual-repair', 0
WHERE NOT EXISTS (
  SELECT 1 FROM product_property WHERE name = '颜色' AND deleted = b'0'
);

SET @color_property_id := (
  SELECT id FROM product_property WHERE name = '颜色' AND deleted = b'0' ORDER BY id LIMIT 1
);

UPDATE product_property_value
SET property_id = @color_property_id, name = '红色', remark = '本地商品规格联调'
WHERE id = 9 AND property_id = 4 AND name = '??';

UPDATE product_property_value
SET remark = '本地商品规格联调'
WHERE id IN (10, 11) AND property_id = 4 AND name IN ('300ml', '500ml');

INSERT INTO product_property_value (property_id, name, remark, creator, updater, tenant_id)
SELECT @color_property_id, '蓝色', '本地商品规格联调', 'manual-repair', 'manual-repair', 0
WHERE @color_property_id IS NOT NULL
  AND NOT EXISTS (
    SELECT 1 FROM product_property_value
    WHERE property_id = @color_property_id AND name = '蓝色' AND deleted = b'0'
  );

SELECT p.id, p.name AS property_name, v.id AS value_id, v.name AS value_name
FROM product_property p
LEFT JOIN product_property_value v ON v.property_id = p.id AND v.deleted = b'0'
WHERE p.id = 4 OR p.name = '颜色'
ORDER BY p.id, v.id;
