-- UTF-8. Execute after marketplace_menu_init.sql so the Merchant page menu exists.
-- Creates a least-privilege Phase-1 role; it never changes super_admin permissions.
INSERT INTO system_role (name, code, sort, data_scope, data_scope_dept_ids, status, type, remark, creator, updater, deleted, tenant_id)
SELECT '非遗平台管理员', 'heritage_platform_admin', 90, 1, '', 0, 2, '一期非遗平台后台最小权限', 'manual-init', 'manual-init', b'0', 1
WHERE NOT EXISTS (SELECT 1 FROM system_role WHERE code='heritage_platform_admin' AND tenant_id=1 AND deleted=b'0');

INSERT INTO system_role_menu (role_id, menu_id, creator, updater, deleted, tenant_id)
SELECT r.id, m.id, 'manual-init', 'manual-init', b'0', 1
FROM system_role r
JOIN system_menu m ON m.deleted=b'0'
WHERE r.code='heritage_platform_admin' AND r.tenant_id=1 AND r.deleted=b'0'
  AND (
    m.id IN (1, 2, 100, 101, 102, 1090, 1243)
    OR m.component='marketplace/merchant/index'
    OR m.permission IN ('marketplace:merchant:query','marketplace:merchant:create','marketplace:merchant:update')
  )
  AND NOT EXISTS (
    SELECT 1 FROM system_role_menu rm
    WHERE rm.role_id=r.id AND rm.menu_id=m.id AND rm.tenant_id=1 AND rm.deleted=b'0'
  );
