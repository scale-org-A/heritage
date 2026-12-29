-- 非遗平台管理员菜单白名单重置（RuoYi/Yudao 2026.07）
-- 仅影响 role.code = 'heritage_admin' 的 system_role_menu 关联；可重复执行。
-- 不删除 system_menu，不修改 super_admin 或其他角色，不修改业务表。

START TRANSACTION;

DROP TEMPORARY TABLE IF EXISTS tmp_heritage_admin_menu_whitelist;
CREATE TEMPORARY TABLE tmp_heritage_admin_menu_whitelist (
  menu_id BIGINT NOT NULL PRIMARY KEY
) ENGINE = MEMORY;

-- 顶级目录与业务页面：商城、系统管理、基础设施。
INSERT IGNORE INTO tmp_heritage_admin_menu_whitelist (menu_id)
SELECT m.id
FROM system_menu m
WHERE m.deleted = b'0'
  AND (
    (m.type = 1 AND m.parent_id = 0 AND m.path IN ('/marketplace', '/system', '/infra'))
    OR m.component IN (
      'marketplace/merchant/index',
      'mall/product/spu/index',
      'mall/product/category/index',
      'marketplace/order/index',
      'system/user/index',
      'system/role/index',
      'system/menu/index',
      'infra/file/index'
    )
  );

-- 仅保留页面实际需要的按钮权限；不通过名称或不稳定菜单 ID 匹配。
INSERT IGNORE INTO tmp_heritage_admin_menu_whitelist (menu_id)
SELECT m.id
FROM system_menu m
WHERE m.deleted = b'0'
  AND m.type = 3
  AND m.permission IN (
    'marketplace:merchant:query', 'marketplace:merchant:create', 'marketplace:merchant:update',
    'marketplace:order:query', 'marketplace:order:update',
    'product:spu:query', 'product:spu:create', 'product:spu:update', 'product:spu:delete',
    'product:category:query', 'product:category:create', 'product:category:update', 'product:category:delete',
    'system:user:query', 'system:user:create', 'system:user:update', 'system:user:update-password',
    'system:role:query', 'system:role:create', 'system:role:update',
    'system:permission:assign-role-menu', 'system:permission:assign-user-role',
    'system:menu:query', 'system:menu:create', 'system:menu:update',
    'infra:file:query', 'infra:file:delete'
  );

-- 仅清理 heritage_admin 当前的角色-菜单关联。
DELETE rm
FROM system_role_menu rm
JOIN system_role r ON r.id = rm.role_id
WHERE r.code = 'heritage_admin' AND r.deleted = b'0';

-- 根据稳定 role code 写回白名单授权。
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id)
SELECT r.id, w.menu_id, 'heritage-admin-whitelist', NOW(), 'heritage-admin-whitelist', NOW(), b'0', 0
FROM system_role r
JOIN tmp_heritage_admin_menu_whitelist w
WHERE r.code = 'heritage_admin' AND r.deleted = b'0';

DROP TEMPORARY TABLE IF EXISTS tmp_heritage_admin_menu_whitelist;
COMMIT;

-- 只读验收
SELECT COUNT(*) AS heritage_admin_menu_relation_count
FROM system_role_menu rm
JOIN system_role r ON r.id = rm.role_id
WHERE r.code = 'heritage_admin' AND r.deleted = b'0' AND rm.deleted = b'0';
