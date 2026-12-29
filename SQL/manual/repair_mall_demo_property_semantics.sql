-- Correct the verified Demo semantic mismatch only.
-- property 3 has exclusively color values and is used only by DEV_DEMO SPU 44.
-- No property value or historical SKU is deleted.
SET NAMES utf8mb4;

UPDATE product_property
SET name = '颜色', updater = 'manual-repair'
WHERE id = 3
  AND name = '材质'
  AND deleted = b'0'
  AND (SELECT COUNT(*) FROM product_property_value WHERE property_id = 3 AND deleted = b'0') = 3
  AND NOT EXISTS (
    SELECT 1 FROM product_property_value
    WHERE property_id = 3 AND deleted = b'0' AND name NOT IN ('经典蓝', '靛青', '浅蓝')
  );

UPDATE product_sku
SET properties = JSON_SET(properties, '$[0].propertyName', '颜色'), updater = 'manual-repair'
WHERE spu_id = 44
  AND deleted = b'0'
  AND JSON_LENGTH(properties) = 1
  AND JSON_EXTRACT(properties, '$[0].propertyId') = 3
  AND JSON_UNQUOTE(JSON_EXTRACT(properties, '$[0].valueName')) IN ('经典蓝', '靛青', '浅蓝');

SELECT id, name FROM product_property WHERE id = 3;
SELECT id, spu_id, properties FROM product_sku WHERE spu_id = 44 ORDER BY id;
