-- Local development only. Execute manually against heritage_ruoyi.
-- Idempotent: never creates a second active Shop for the existing DEV_TEST merchants.
INSERT INTO marketplace_shop (merchant_id, shop_no, name, status, creator, updater, deleted)
SELECT m.id, CONCAT('AUTO_MERCHANT_', m.id), m.name, m.status,
       'manual-backfill', 'manual-backfill', b'0'
FROM marketplace_merchant m
WHERE m.deleted = b'0'
  AND m.merchant_no IN ('DEV_TEST_MERCHANT_A', 'DEV_TEST_MERCHANT_B')
  AND NOT EXISTS (
      SELECT 1 FROM marketplace_shop s
      WHERE s.merchant_id = m.id AND s.deleted = b'0'
  );
