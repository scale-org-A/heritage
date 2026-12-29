-- UTF-8. Manual execution only. Adds Marketplace Order Management without touching Mall Trade menus.
SET @marketplace_root_id := (SELECT id FROM system_menu WHERE parent_id = 0 AND path = '/marketplace' AND deleted = b'0' LIMIT 1);

INSERT INTO system_menu (name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, updater, deleted)
SELECT '订单管理', '', 2, 20, @marketplace_root_id, 'order', 'ep:Tickets', 'marketplace/order/index', 'MarketplaceOrder', 0, b'1', b'1', b'1', 'system', 'system', b'0'
WHERE @marketplace_root_id IS NOT NULL
  AND NOT EXISTS (SELECT 1 FROM system_menu WHERE parent_id = @marketplace_root_id AND path = 'order' AND deleted = b'0');

SET @marketplace_order_menu_id := (SELECT id FROM system_menu WHERE parent_id = @marketplace_root_id AND path = 'order' AND deleted = b'0' LIMIT 1);

INSERT INTO system_menu (name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, updater, deleted)
SELECT '订单查询', 'marketplace:order:query', 3, 1, @marketplace_order_menu_id, '', '#', NULL, NULL, 0, b'1', b'1', b'1', 'system', 'system', b'0'
WHERE @marketplace_order_menu_id IS NOT NULL
  AND NOT EXISTS (SELECT 1 FROM system_menu WHERE permission = 'marketplace:order:query' AND deleted = b'0');

INSERT INTO system_menu (name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, updater, deleted)
SELECT '订单发货', 'marketplace:order:update', 3, 2, @marketplace_order_menu_id, '', '#', NULL, NULL, 0, b'1', b'1', b'1', 'system', 'system', b'0'
WHERE @marketplace_order_menu_id IS NOT NULL
  AND NOT EXISTS (SELECT 1 FROM system_menu WHERE permission = 'marketplace:order:update' AND deleted = b'0');

-- Grant only the Marketplace order menu and its permissions to the existing non-heritage admin role if present.
INSERT INTO system_role_menu (role_id, menu_id, creator, updater, deleted)
SELECT r.id, m.id, 'system', 'system', b'0'
FROM system_role r JOIN system_menu m ON m.deleted = b'0'
WHERE r.code = 'heritage_admin' AND r.deleted = b'0'
  AND (m.id = @marketplace_order_menu_id OR m.permission IN ('marketplace:order:query', 'marketplace:order:update'))
  AND NOT EXISTS (SELECT 1 FROM system_role_menu rm WHERE rm.role_id = r.id AND rm.menu_id = m.id AND rm.deleted = b'0');
