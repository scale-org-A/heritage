-- Remove only the four confirmed, unreferenced duplicate Phase-5A ETL categories.
-- The referenced canonical categories are 16, 17, 18 and 19. This is soft-delete only.
START TRANSACTION;

UPDATE product_category AS category_row
SET deleted = b'1', updater = 'mall-category-cleanup'
WHERE category_row.id IN (20, 21, 22, 23)
  AND category_row.deleted = b'0'
  AND NOT EXISTS (
    SELECT 1
    FROM product_spu AS spu
    WHERE spu.category_id = category_row.id
      AND spu.deleted = b'0'
  );

COMMIT;
