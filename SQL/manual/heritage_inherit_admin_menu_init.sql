-- Heritage/Inherit menu and heritage_admin grant. UTF-8, idempotent, no delete permission.
SET @root_id := (SELECT id FROM system_menu WHERE parent_id = 0 AND path = 'heritage' AND deleted = b'0' ORDER BY id LIMIT 1);
UPDATE system_menu SET name = CONVERT(0xE99D9EE98197E7AEA1E79086 USING utf8mb4) WHERE id = @root_id;
INSERT INTO system_menu (name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, updater, deleted)
SELECT CONVERT(0xE99D9EE98197E7AEA1E79086 USING utf8mb4), '', 1, 16, 0, 'heritage', 'ep:medal', NULL, NULL, 0, b'1', b'1', b'1', 'admin', 'admin', b'0' WHERE @root_id IS NULL;
SET @root_id := (SELECT id FROM system_menu WHERE parent_id = 0 AND path = 'heritage' AND deleted = b'0' ORDER BY id LIMIT 1);

SET @system_menu_id := (SELECT id FROM system_menu WHERE parent_id = @root_id AND path = 'product-system' AND deleted = b'0' ORDER BY id LIMIT 1);
UPDATE system_menu SET name = CONVERT(0xE99D9EE98197E4BAA7E59381E4BD93E7B3BB USING utf8mb4) WHERE id = @system_menu_id;
INSERT INTO system_menu (name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, updater, deleted)
SELECT CONVERT(0xE99D9EE98197E4BAA7E59381E4BD93E7B3BB USING utf8mb4), 'heritage:product-system:query', 2, 1, @root_id, 'product-system', 'ep:collection-tag', 'heritage/productSystem/index', 'HeritageProductSystem', 0, b'1', b'1', b'1', 'admin', 'admin', b'0' WHERE @system_menu_id IS NULL;
SET @system_menu_id := (SELECT id FROM system_menu WHERE parent_id = @root_id AND path = 'product-system' AND deleted = b'0' ORDER BY id LIMIT 1);
INSERT INTO system_menu (name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, updater, deleted)
SELECT CONVERT(0xE69FA5E8AFA2 USING utf8mb4), 'heritage:product-system:query', 3, 1, @system_menu_id, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', 'admin', b'0'
WHERE NOT EXISTS (SELECT 1 FROM system_menu WHERE parent_id = @system_menu_id AND permission = 'heritage:product-system:query' AND type = 3 AND deleted = b'0');
UPDATE system_menu SET name = CONVERT(0xE69FA5E8AFA2 USING utf8mb4)
WHERE parent_id = @system_menu_id AND permission = 'heritage:product-system:query' AND type = 3 AND deleted = b'0';

SET @inheritor_menu_id := (SELECT id FROM system_menu WHERE parent_id = @root_id AND path = 'inheritor' AND deleted = b'0' ORDER BY id LIMIT 1);
INSERT INTO system_menu (name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, updater, deleted)
SELECT CONVERT(0xE4BCA0E689BFE4BABAE7AEA1E79086 USING utf8mb4), 'inherit:inheritor:query', 2, 2, @root_id, 'inheritor', 'ep:user', 'inherit/inheritor/index', 'InheritInheritor', 0, b'1', b'1', b'1', 'admin', 'admin', b'0' WHERE @inheritor_menu_id IS NULL;
SET @inheritor_menu_id := (SELECT id FROM system_menu WHERE parent_id = @root_id AND path = 'inheritor' AND deleted = b'0' ORDER BY id LIMIT 1);
INSERT INTO system_menu (name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, updater, deleted)
SELECT CONVERT(0xE69FA5E8AFA2 USING utf8mb4), 'inherit:inheritor:query', 3, 1, @inheritor_menu_id, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', 'admin', b'0'
WHERE NOT EXISTS (SELECT 1 FROM system_menu WHERE parent_id = @inheritor_menu_id AND permission = 'inherit:inheritor:query' AND type = 3 AND deleted = b'0');
INSERT INTO system_menu (name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, updater, deleted)
SELECT CONVERT(0xE696B0E5A29E USING utf8mb4), 'inherit:inheritor:create', 3, 2, @inheritor_menu_id, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', 'admin', b'0'
WHERE NOT EXISTS (SELECT 1 FROM system_menu WHERE parent_id = @inheritor_menu_id AND permission = 'inherit:inheritor:create' AND type = 3 AND deleted = b'0');
INSERT INTO system_menu (name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, updater, deleted)
SELECT CONVERT(0xE4BFAEE694B9 USING utf8mb4), 'inherit:inheritor:update', 3, 3, @inheritor_menu_id, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', 'admin', b'0'
WHERE NOT EXISTS (SELECT 1 FROM system_menu WHERE parent_id = @inheritor_menu_id AND permission = 'inherit:inheritor:update' AND type = 3 AND deleted = b'0');

SET @role_id := (SELECT id FROM system_role WHERE code = 'heritage_admin' AND deleted = b'0' ORDER BY id LIMIT 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, updater)
SELECT @role_id, m.id, 'admin', 'admin' FROM system_menu m
WHERE @role_id IS NOT NULL AND m.deleted = b'0' AND (m.id = @root_id OR m.parent_id IN (@root_id, @system_menu_id, @inheritor_menu_id) OR m.permission IN ('heritage:product-system:query', 'inherit:inheritor:query', 'inherit:inheritor:create', 'inherit:inheritor:update'))
AND NOT EXISTS (SELECT 1 FROM system_role_menu rm WHERE rm.role_id = @role_id AND rm.menu_id = m.id);

-- Additional inherited Admin operations: no DELETE permission is created or granted.
INSERT INTO system_menu (name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, updater, deleted)
SELECT p.permission, p.permission, 3, p.sort, @inheritor_menu_id, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', 'admin', b'0'
FROM (
  SELECT 'inherit:inheritor:audit' AS permission, 4 AS sort UNION ALL
  SELECT 'inherit:inheritor-qualification:query', 10 UNION ALL SELECT 'inherit:inheritor-qualification:create', 11 UNION ALL SELECT 'inherit:inheritor-qualification:update', 12 UNION ALL
  SELECT 'inherit:inheritor-work:query', 20 UNION ALL SELECT 'inherit:inheritor-work:create', 21 UNION ALL SELECT 'inherit:inheritor-work:update', 22 UNION ALL
  SELECT 'inherit:inheritor-project-relation:query', 30 UNION ALL SELECT 'inherit:inheritor-project-relation:create', 31 UNION ALL SELECT 'inherit:inheritor-project-relation:update', 32 UNION ALL
  SELECT 'inherit:inheritor-product-relation:query', 40 UNION ALL SELECT 'inherit:inheritor-product-relation:create', 41 UNION ALL SELECT 'inherit:inheritor-product-relation:update', 42 UNION ALL
  SELECT 'inherit:inheritor-service-relation:query', 50 UNION ALL SELECT 'inherit:inheritor-service-relation:create', 51 UNION ALL SELECT 'inherit:inheritor-service-relation:update', 52
) p WHERE NOT EXISTS (SELECT 1 FROM system_menu m WHERE m.parent_id = @inheritor_menu_id AND m.permission = p.permission AND m.deleted = b'0');
INSERT INTO system_role_menu (role_id, menu_id, creator, updater)
SELECT @role_id, m.id, 'admin', 'admin' FROM system_menu m
WHERE @role_id IS NOT NULL AND m.parent_id = @inheritor_menu_id AND m.permission LIKE 'inherit:inheritor%'
AND m.permission NOT LIKE '%:delete'
AND NOT EXISTS (SELECT 1 FROM system_role_menu rm WHERE rm.role_id = @role_id AND rm.menu_id = m.id);
