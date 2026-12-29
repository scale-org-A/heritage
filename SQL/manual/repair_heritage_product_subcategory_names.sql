-- Repair only the 16 Phase-1 heritage leaf categories that were previously persisted as '?' characters.
-- Safe to rerun: each statement is scoped by the stable id, parent_id and the exact damaged name.
SET NAMES utf8mb4;

UPDATE product_category SET name = '文创摆件' WHERE id = 52 AND parent_id = 17 AND name = '????';
UPDATE product_category SET name = '文创礼盒' WHERE id = 53 AND parent_id = 17 AND name = '????';
UPDATE product_category SET name = '文创用品' WHERE id = 54 AND parent_id = 17 AND name = '????';
UPDATE product_category SET name = '文创配饰' WHERE id = 55 AND parent_id = 17 AND name = '????';

UPDATE product_category SET name = '团扇' WHERE id = 56 AND parent_id = 16 AND name = '??';
UPDATE product_category SET name = '刺绣' WHERE id = 57 AND parent_id = 16 AND name = '??';
UPDATE product_category SET name = '陶瓷' WHERE id = 58 AND parent_id = 16 AND name = '??';
UPDATE product_category SET name = '编织' WHERE id = 59 AND parent_id = 16 AND name = '??';

UPDATE product_category SET name = '茶饮' WHERE id = 60 AND parent_id = 19 AND name = '??';
UPDATE product_category SET name = '糕点' WHERE id = 61 AND parent_id = 19 AND name = '??';
UPDATE product_category SET name = '地方特产' WHERE id = 62 AND parent_id = 19 AND name = '????';
UPDATE product_category SET name = '食品礼盒' WHERE id = 63 AND parent_id = 19 AND name = '????';

UPDATE product_category SET name = '服装' WHERE id = 64 AND parent_id = 18 AND name = '??';
UPDATE product_category SET name = '围巾' WHERE id = 65 AND parent_id = 18 AND name = '??';
UPDATE product_category SET name = '包袋' WHERE id = 66 AND parent_id = 18 AND name = '??';
UPDATE product_category SET name = '饰品' WHERE id = 67 AND parent_id = 18 AND name = '??';

SELECT id, parent_id, name
FROM product_category
WHERE id BETWEEN 52 AND 67
ORDER BY id;
