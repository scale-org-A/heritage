-- UTF-8 manual repair. Generated only from the local RuoYi-Vue-Pro v2026.07 SQL baseline.
-- This file intentionally changes display names only; do not run the upstream initialization SQL.

UPDATE system_menu SET name = '系统管理'
WHERE id = 1 AND name LIKE '%?%' AND path = '/system' AND permission = '';
UPDATE system_menu SET name = '基础设施'
WHERE id = 2 AND name LIKE '%?%' AND path = '/infra' AND permission = '';
UPDATE system_menu SET name = '用户管理'
WHERE id = 4 AND name LIKE '%?%' AND path = 'user' AND component = 'system/user/index' AND permission = 'system:user:list';
UPDATE system_menu SET name = '角色管理'
WHERE id = 5 AND name LIKE '%?%' AND path = 'role' AND component = 'system/role/index' AND permission = '';
UPDATE system_menu SET name = '菜单管理'
WHERE id = 6 AND name LIKE '%?%' AND path = 'menu' AND component = 'system/menu/index' AND permission = '';
UPDATE system_menu SET name = '部门管理'
WHERE id = 7 AND name LIKE '%?%' AND path = 'dept' AND component = 'system/dept/index' AND permission = '';

UPDATE system_users SET nickname = '管理员'
WHERE username = 'admin' AND nickname LIKE '%?%';

UPDATE system_role SET name = '超级管理员'
WHERE code = 'super_admin' AND name LIKE '%?%';
UPDATE system_role SET name = '普通角色'
WHERE code = 'common' AND name LIKE '%?%';

UPDATE system_dept SET name = '芋道源码'
WHERE id = 100 AND name LIKE '%?%' AND parent_id = 0;
UPDATE system_dept SET name = '深圳总公司'
WHERE id = 101 AND name LIKE '%?%' AND parent_id = 100;
UPDATE system_dept SET name = '长沙分公司'
WHERE id = 102 AND name LIKE '%?%' AND parent_id = 100;

SELECT COUNT(*) AS broken_menu_count FROM system_menu WHERE name LIKE '%?%';
SELECT id, name, path, component, permission FROM system_menu WHERE name LIKE '%?%' ORDER BY id;
SELECT id, username, nickname FROM system_users WHERE nickname LIKE '%?%';
