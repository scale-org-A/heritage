-- Allow the existing dynamic SKU property/value APIs for the existing heritage_admin role.
-- This only creates a missing role-menu relation; it changes no menu, role, or permission definition.
SET NAMES utf8mb4;

INSERT INTO system_role_menu (role_id, menu_id, creator, updater, tenant_id)
SELECT r.id, m.id, 'manual-grant', 'manual-grant', 0
FROM system_role r
JOIN system_menu m ON m.permission = 'product:property:create' AND m.deleted = b'0'
WHERE r.code = 'heritage_admin'
  AND r.deleted = b'0'
  AND NOT EXISTS (
    SELECT 1 FROM system_role_menu rm WHERE rm.role_id = r.id AND rm.menu_id = m.id
  );

SELECT r.code, m.permission
FROM system_role_menu rm
JOIN system_role r ON r.id = rm.role_id
JOIN system_menu m ON m.id = rm.menu_id
WHERE r.code = 'heritage_admin' AND m.permission = 'product:property:create';
