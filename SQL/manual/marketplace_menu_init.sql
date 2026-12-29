-- Marketplace dynamic menu initialization for Yudao v2026.07.
-- Execute manually against heritage_ruoyi with a UTF-8 (utf8mb4) client.
-- This script is intentionally idempotent and does not modify existing menu/role records.

START TRANSACTION;

-- 1) Top-level directory: Marketplace
INSERT INTO system_menu (
    name, permission, type, sort, parent_id, path, icon, component, component_name,
    status, visible, keep_alive, always_show, creator, updater, deleted
)
SELECT
    'Marketplace', '', 1, 30, 0, 'marketplace', 'ep:shop', NULL, NULL,
    0, b'1', b'1', b'1', 'manual-sql', 'manual-sql', b'0'
WHERE NOT EXISTS (
    SELECT 1
    FROM system_menu
    WHERE parent_id = 0 AND path = 'marketplace' AND type = 1 AND deleted = b'0'
);

-- 2) Dynamic page menu. The component is resolved by admin-web/src/utils/routerHelper.ts.
INSERT INTO system_menu (
    name, permission, type, sort, parent_id, path, icon, component, component_name,
    status, visible, keep_alive, always_show, creator, updater, deleted
)
SELECT
    '商户管理', 'marketplace:merchant:query', 2, 1, parent_menu.id,
    'merchant', 'ep:shop', 'marketplace/merchant/index', 'MarketplaceMerchant',
    0, b'1', b'1', b'1', 'manual-sql', 'manual-sql', b'0'
FROM system_menu parent_menu
WHERE parent_menu.parent_id = 0
  AND parent_menu.path = 'marketplace'
  AND parent_menu.type = 1
  AND parent_menu.deleted = b'0'
  AND NOT EXISTS (
      SELECT 1
      FROM system_menu child_menu
      WHERE child_menu.parent_id = parent_menu.id
        AND child_menu.path = 'merchant'
        AND child_menu.type = 2
        AND child_menu.deleted = b'0'
  );

-- 3) Button permissions. Reuses the existing backend permission codes.
INSERT INTO system_menu (
    name, permission, type, sort, parent_id, path, icon, component, component_name,
    status, visible, keep_alive, always_show, creator, updater, deleted
)
SELECT permission_menu.name, permission_menu.permission, 3, permission_menu.sort, page_menu.id,
       '', '#', NULL, NULL, 0, b'1', b'1', b'1', 'manual-sql', 'manual-sql', b'0'
FROM system_menu page_menu
CROSS JOIN (
    SELECT '查询' AS name, 'marketplace:merchant:query' AS permission, 1 AS sort
    UNION ALL SELECT '新增', 'marketplace:merchant:create', 2
    UNION ALL SELECT '编辑', 'marketplace:merchant:update', 3
) permission_menu
WHERE page_menu.parent_id = (
        SELECT id
        FROM system_menu
        WHERE parent_id = 0 AND path = 'marketplace' AND type = 1 AND deleted = b'0'
        ORDER BY id
        LIMIT 1
      )
  AND page_menu.path = 'merchant'
  AND page_menu.type = 2
  AND page_menu.deleted = b'0'
  AND NOT EXISTS (
      SELECT 1
      FROM system_menu existing_menu
      WHERE existing_menu.parent_id = page_menu.id
        AND existing_menu.permission = permission_menu.permission
        AND existing_menu.type = 3
        AND existing_menu.deleted = b'0'
  );

-- 4) Grant only the Marketplace menu tree to the existing stable super-admin role code.
-- No role is created, renamed, reset, or assumed by numeric role ID.
INSERT INTO system_role_menu (role_id, menu_id, creator, updater, deleted, tenant_id)
SELECT admin_role.id, granted_menu.id, 'manual-sql', 'manual-sql', b'0', admin_role.tenant_id
FROM system_role admin_role
JOIN system_menu granted_menu
  ON granted_menu.deleted = b'0'
WHERE admin_role.code = 'super_admin'
  AND admin_role.deleted = b'0'
  AND (
      (granted_menu.parent_id = 0 AND granted_menu.path = 'marketplace' AND granted_menu.type = 1)
      OR granted_menu.parent_id IN (
          SELECT id
          FROM system_menu
          WHERE parent_id = 0 AND path = 'marketplace' AND type = 1 AND deleted = b'0'
      )
      OR granted_menu.parent_id IN (
          SELECT id
          FROM system_menu
          WHERE parent_id IN (
              SELECT id
              FROM system_menu
              WHERE parent_id = 0 AND path = 'marketplace' AND type = 1 AND deleted = b'0'
          )
            AND path = 'merchant'
            AND type = 2
            AND deleted = b'0'
      )
  )
  AND NOT EXISTS (
      SELECT 1
      FROM system_role_menu existing_mapping
      WHERE existing_mapping.role_id = admin_role.id
        AND existing_mapping.menu_id = granted_menu.id
        AND existing_mapping.deleted = b'0'
  );

COMMIT;

-- Manual verification (read-only):
-- SELECT id, name, parent_id, type, path, component, permission
-- FROM system_menu
-- WHERE path = 'marketplace' OR component = 'marketplace/merchant/index'
--    OR permission LIKE 'marketplace:merchant:%'
-- ORDER BY parent_id, type, sort, id;
