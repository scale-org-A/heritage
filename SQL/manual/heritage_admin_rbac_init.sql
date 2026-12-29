-- Local development RBAC bootstrap for the heritage platform acceptance account.
-- Names use UTF-8 byte literals so execution is independent of Windows console code pages.
-- This script is idempotent and changes only the heritage_admin role/menu tree.

START TRANSACTION;

UPDATE system_role
SET code = 'heritage_admin', updater = 'rbac-freeze'
WHERE id = 163 AND deleted = b'0' AND code = 'heritage_platform_admin'
  AND NOT EXISTS (
    SELECT 1 FROM (SELECT id FROM system_role WHERE deleted = b'0' AND code = 'heritage_admin' AND id <> 163) AS existing_role
  );

UPDATE system_menu
SET name = CONVERT(0xE59586E59F8EE7AEA1E79086 USING utf8mb4),
    path = '/marketplace', icon = 'ep:shop', component = '', component_name = NULL,
    status = 0, visible = b'1', deleted = b'0', updater = 'rbac-freeze'
WHERE id = 6746;

UPDATE system_menu
SET parent_id = 6746, name = CONVERT(0xE59586E59381E7AEA1E79086 USING utf8mb4), updater = 'rbac-freeze'
WHERE id = 2000 AND deleted = b'0';
UPDATE system_menu
SET name = CONVERT(0xE59586E59381E58886E7B1BB USING utf8mb4), updater = 'rbac-freeze'
WHERE id = 2002 AND deleted = b'0';
UPDATE system_menu
SET name = CONVERT(0xE59586E59381E58897E8A1A8 USING utf8mb4), updater = 'rbac-freeze'
WHERE id = 2014 AND deleted = b'0';
UPDATE system_menu
SET name = CONVERT(0xE58886E7B1BBE69FA5E8AFA2 USING utf8mb4), updater = 'rbac-freeze'
WHERE id = 2003 AND deleted = b'0';
UPDATE system_menu
SET name = CONVERT(0xE59586E59381E69FA5E8AFA2 USING utf8mb4), updater = 'rbac-freeze'
WHERE id = 2015 AND deleted = b'0';
UPDATE system_menu
SET name = CONVERT(0xE8A792E889B2E69FA5E8AFA2 USING utf8mb4), updater = 'rbac-freeze'
WHERE id = 1008 AND deleted = b'0';
UPDATE system_menu
SET name = CONVERT(0xE88F9CE58D95E69FA5E8AFA2 USING utf8mb4), updater = 'rbac-freeze'
WHERE id = 1013 AND deleted = b'0';
UPDATE system_menu
SET name = CONVERT(0xE69687E4BBB6E69FA5E8AFA2 USING utf8mb4), updater = 'rbac-freeze'
WHERE id = 1091 AND deleted = b'0';
UPDATE system_menu
SET name = CASE id
  WHEN 1001 THEN CONVERT(0xE794A8E688B7E69FA5E8AFA2 USING utf8mb4)
  WHEN 1002 THEN CONVERT(0xE696B0E5A29EE794A8E688B7 USING utf8mb4)
  WHEN 1003 THEN CONVERT(0xE7BC96E8BE91E794A8E688B7 USING utf8mb4)
  WHEN 1007 THEN CONVERT(0xE9878DE7BDAEE5AF86E7A081 USING utf8mb4)
  WHEN 1009 THEN CONVERT(0xE696B0E5A29EE8A792E889B2 USING utf8mb4)
  WHEN 1010 THEN CONVERT(0xE7BC96E8BE91E8A792E889B2 USING utf8mb4)
  WHEN 1063 THEN CONVERT(0xE58886E9858DE88F9CE58D95E69D83E99990 USING utf8mb4)
  WHEN 1065 THEN CONVERT(0xE58886E9858DE794A8E688B7E8A792E889B2 USING utf8mb4)
  WHEN 1014 THEN CONVERT(0xE696B0E5A29EE88F9CE58D95 USING utf8mb4)
  WHEN 1015 THEN CONVERT(0xE7BC96E8BE91E88F9CE58D95 USING utf8mb4)
  WHEN 2004 THEN CONVERT(0xE696B0E5A29EE58886E7B1BB USING utf8mb4)
  WHEN 2005 THEN CONVERT(0xE7BC96E8BE91E58886E7B1BB USING utf8mb4)
  WHEN 2006 THEN CONVERT(0xE588A0E999A4E58886E7B1BB USING utf8mb4)
  WHEN 2016 THEN CONVERT(0xE696B0E5A29EE59586E59381 USING utf8mb4)
  WHEN 2017 THEN CONVERT(0xE7BC96E8BE91E59586E59381 USING utf8mb4)
  WHEN 2018 THEN CONVERT(0xE588A0E999A4E59586E59381 USING utf8mb4)
  ELSE name END,
  updater = 'rbac-freeze'
WHERE id IN (1001,1002,1003,1007,1009,1010,1063,1065,1014,1015,2004,2005,2006,2016,2017,2018)
  AND deleted = b'0';

INSERT INTO system_menu (name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, updater, deleted)
SELECT CONVERT(0xE59586E688B7E7AEA1E79086 USING utf8mb4), 'marketplace:merchant:query', 2, 1, 6746,
       'merchant', 'ep:shop', 'marketplace/merchant/index', 'MarketplaceMerchant', 0, b'1', b'1', b'1',
       'rbac-freeze', 'rbac-freeze', b'0'
WHERE NOT EXISTS (
  SELECT 1 FROM system_menu WHERE deleted = b'0' AND component = 'marketplace/merchant/index'
);

UPDATE system_menu
SET name = CONVERT(0xE59586E688B7E7AEA1E79086 USING utf8mb4),
    parent_id = 6746, path = 'merchant', icon = 'ep:shop', component_name = 'MarketplaceMerchant',
    status = 0, visible = b'1', updater = 'rbac-freeze'
WHERE deleted = b'0' AND component = 'marketplace/merchant/index';

SET @merchant_menu_id = (
  SELECT id FROM system_menu WHERE deleted = b'0' AND component = 'marketplace/merchant/index' ORDER BY id LIMIT 1
);
UPDATE system_menu
SET parent_id = @merchant_menu_id,
    name = CASE permission
      WHEN 'marketplace:merchant:query' THEN CONVERT(0xE59586E688B7E69FA5E8AFA2 USING utf8mb4)
      WHEN 'marketplace:merchant:create' THEN CONVERT(0xE696B0E5A29EE59586E688B7 USING utf8mb4)
      WHEN 'marketplace:merchant:update' THEN CONVERT(0xE7BC96E8BE91E59586E688B7 USING utf8mb4)
      ELSE name END,
    updater = 'rbac-freeze'
WHERE id IN (6747, 6748, 6753) AND deleted = b'0';

SET @heritage_role_id = (SELECT id FROM system_role WHERE deleted = b'0' AND code = 'heritage_admin' ORDER BY id LIMIT 1);
DELETE FROM system_role_menu WHERE role_id = @heritage_role_id;
INSERT INTO system_role_menu (role_id, menu_id, creator, updater, deleted, tenant_id)
SELECT @heritage_role_id, id, 'rbac-freeze', 'rbac-freeze', b'0', 1
FROM system_menu
WHERE deleted = b'0' AND id IN (
  1,100,1001,1002,1003,1007,
  101,1008,1009,1010,1063,1065,
  102,1013,1014,1015,
  2,1243,1090,1091,
  6746,2000,2002,2003,2004,2005,2006,2014,2015,2016,2017,2018,
  @merchant_menu_id,6747,6748,6753
);

COMMIT;
