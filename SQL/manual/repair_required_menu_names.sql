-- UTF-8. Repairs only Phase-1 heritage platform display names confirmed from
-- the local RuoYi-Vue-Pro v2026.07 initialization SQL. Do not execute full init SQL.
UPDATE system_menu SET name='系统管理' WHERE id=1 AND name LIKE '%?%' AND path='/system' AND permission='';
UPDATE system_menu SET name='基础设施' WHERE id=2 AND name LIKE '%?%' AND path='/infra' AND permission='';
UPDATE system_menu SET name='用户管理' WHERE id=100 AND name LIKE '%?%' AND path='user' AND component='system/user/index' AND permission='system:user:list';
UPDATE system_menu SET name='角色管理' WHERE id=101 AND name LIKE '%?%' AND path='role' AND component='system/role/index';
UPDATE system_menu SET name='菜单管理' WHERE id=102 AND name LIKE '%?%' AND path='menu' AND component='system/menu/index';
UPDATE system_menu SET name='部门管理' WHERE id=103 AND name LIKE '%?%' AND path='dept' AND component='system/dept/index';
UPDATE system_menu SET name='岗位管理' WHERE id=104 AND name LIKE '%?%' AND path='post' AND component='system/post/index';
UPDATE system_menu SET name='字典管理' WHERE id=105 AND name LIKE '%?%' AND path='dict' AND component='system/dict/index';
UPDATE system_menu SET name='参数配置' WHERE id=106 AND name LIKE '%?%' AND path='config' AND component='infra/config/index';
UPDATE system_menu SET name='通知公告' WHERE id=107 AND name LIKE '%?%' AND path='notice' AND component='system/notice/index';
UPDATE system_menu SET name='文件管理' WHERE id=1243 AND name LIKE '%?%' AND path='file' AND parent_id=2;
UPDATE system_menu SET name='文件管理' WHERE id=1090 AND name LIKE '%?%' AND path='file' AND component='infra/file/index';
UPDATE system_menu SET name='文件配置' WHERE id=1237 AND name LIKE '%?%' AND path='file-config' AND component='infra/fileConfig/index';

SELECT COUNT(*) AS remaining_broken_menu_count FROM system_menu WHERE name LIKE '%?%';
