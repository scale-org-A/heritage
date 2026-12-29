-- Minimal RuoYi delivery-template foundation for the existing ProductSpu.deliveryTemplateId model.
-- This script is idempotent and deliberately contains no trade_order, after-sale, promotion, or pickup-store table.
-- Execute only together with an enabled DeliveryExpressTemplate API; the current Cart-only trade build does not expose it.
SET NAMES utf8mb4;

CREATE TABLE IF NOT EXISTS trade_delivery_express_template (
  id bigint NOT NULL AUTO_INCREMENT,
  name varchar(64) NOT NULL,
  charge_mode tinyint NOT NULL COMMENT '1=按件，2=按重量，3=按体积',
  sort int NOT NULL DEFAULT 0,
  creator varchar(64) DEFAULT '',
  create_time datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updater varchar(64) DEFAULT '',
  update_time datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  deleted bit(1) NOT NULL DEFAULT b'0',
  tenant_id bigint NOT NULL DEFAULT 0,
  PRIMARY KEY (id),
  KEY idx_trade_delivery_express_template_name_deleted (name, deleted)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='快递运费模板';

CREATE TABLE IF NOT EXISTS trade_delivery_express_template_charge (
  id bigint NOT NULL AUTO_INCREMENT,
  template_id bigint NOT NULL,
  area_ids varchar(512) NOT NULL DEFAULT '' COMMENT '区域编号，以逗号分隔；空代表默认区域',
  charge_mode tinyint NOT NULL COMMENT '冗余模板计费方式',
  start_count double NOT NULL,
  start_price int NOT NULL COMMENT '分',
  extra_count double NOT NULL,
  extra_price int NOT NULL COMMENT '分',
  creator varchar(64) DEFAULT '',
  create_time datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updater varchar(64) DEFAULT '',
  update_time datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  deleted bit(1) NOT NULL DEFAULT b'0',
  tenant_id bigint NOT NULL DEFAULT 0,
  PRIMARY KEY (id),
  KEY idx_trade_delivery_express_template_charge_template_id (template_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='快递运费模板计费规则';

CREATE TABLE IF NOT EXISTS trade_delivery_express_template_free (
  id bigint NOT NULL AUTO_INCREMENT,
  template_id bigint NOT NULL,
  area_ids varchar(512) NOT NULL DEFAULT '' COMMENT '区域编号，以逗号分隔',
  free_price int NOT NULL DEFAULT 0 COMMENT '分',
  free_count int NOT NULL DEFAULT 0 COMMENT '件数',
  creator varchar(64) DEFAULT '',
  create_time datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updater varchar(64) DEFAULT '',
  update_time datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  deleted bit(1) NOT NULL DEFAULT b'0',
  tenant_id bigint NOT NULL DEFAULT 0,
  PRIMARY KEY (id),
  KEY idx_trade_delivery_express_template_free_template_id (template_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='快递运费模板包邮规则';

INSERT INTO trade_delivery_express_template (name, charge_mode, sort, creator, updater, tenant_id)
SELECT '全国包邮', 1, 0, 'manual-init', 'manual-init', 0
WHERE NOT EXISTS (
  SELECT 1 FROM trade_delivery_express_template
  WHERE name = '全国包邮' AND deleted = b'0'
);

INSERT INTO trade_delivery_express_template_charge
    (template_id, area_ids, charge_mode, start_count, start_price, extra_count, extra_price, creator, updater, tenant_id)
SELECT t.id, '', 1, 1, 0, 1, 0, 'manual-init', 'manual-init', 0
FROM trade_delivery_express_template t
WHERE t.name = '全国包邮' AND t.deleted = b'0'
  AND NOT EXISTS (
    SELECT 1 FROM trade_delivery_express_template_charge c
    WHERE c.template_id = t.id AND c.deleted = b'0'
  );

SELECT id, name, charge_mode, sort FROM trade_delivery_express_template WHERE deleted = b'0' ORDER BY sort, id;
