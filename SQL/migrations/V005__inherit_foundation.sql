-- Reviewed subset of teammate inherit_migration.sql.
-- Excludes system_menu entries until the Admin routes and pages are integrated.
SET NAMES utf8mb4;

CREATE TABLE IF NOT EXISTS `inherit_inheritor` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(64) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '姓名',
  `pinyin` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '姓名拼音',
  `avatar` varchar(512) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '头像',
  `cover` varchar(512) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '封面图',
  `gender` tinyint NOT NULL DEFAULT '0' COMMENT '性别',
  `phone` varchar(20) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号',
  `id_card` varchar(18) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '身份证号',
  `level` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '传承人级别',
  `province_code` int DEFAULT NULL COMMENT '省编码',
  `city_code` int DEFAULT NULL COMMENT '市编码',
  `district_code` int DEFAULT NULL COMMENT '区县编码',
  `introduction` varchar(500) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '简介',
  `profile` text COLLATE utf8mb4_unicode_ci COMMENT '个人事迹',
  `specialty` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '技艺特长',
  `experience` text COLLATE utf8mb4_unicode_ci COMMENT '从艺经历',
  `audit_status` tinyint NOT NULL DEFAULT '0' COMMENT '审核状态',
  `audit_remark` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '审核备注',
  `audit_time` datetime DEFAULT NULL COMMENT '审核时间',
  `display_status` tinyint NOT NULL DEFAULT '1' COMMENT '展示状态',
  `published_at` datetime DEFAULT NULL COMMENT '发布时间',
  `is_recommend` tinyint NOT NULL DEFAULT '0' COMMENT '是否推荐',
  `recommend_sort` int NOT NULL DEFAULT '0' COMMENT '推荐排序',
  `sort` int NOT NULL DEFAULT '0' COMMENT '排序',
  `status` tinyint NOT NULL DEFAULT '0' COMMENT '状态',
  `creator` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT '0' COMMENT '租户编号',
  PRIMARY KEY (`id`),
  KEY `idx_inheritor_audit` (`audit_status`,`status`),
  KEY `idx_inheritor_region` (`province_code`,`city_code`,`district_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='传承人表';

CREATE TABLE IF NOT EXISTS `inherit_inheritor_qualification` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `inheritor_id` bigint NOT NULL COMMENT '传承人编号',
  `type` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '类型',
  `name` varchar(128) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '名称',
  `level` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '级别',
  `issuer` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '颁发机构',
  `issue_date` date DEFAULT NULL COMMENT '颁发日期',
  `certificate_no` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '证书编号',
  `description` varchar(500) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '说明',
  `image_url` varchar(512) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '图片地址',
  `sort` int NOT NULL DEFAULT '0' COMMENT '排序',
  `status` tinyint NOT NULL DEFAULT '0' COMMENT '状态',
  `creator` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT '0' COMMENT '租户编号',
  PRIMARY KEY (`id`),
  KEY `idx_qualification_inheritor` (`inheritor_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='传承人荣誉/资质表';

CREATE TABLE IF NOT EXISTS `inherit_inheritor_work` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `inheritor_id` bigint NOT NULL COMMENT '传承人编号',
  `name` varchar(128) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '作品名称',
  `cover` varchar(512) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '封面图',
  `images` json DEFAULT NULL COMMENT '作品图片',
  `description` varchar(1000) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '作品描述',
  `year` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创作年份',
  `material` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '材质',
  `technique` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '技法',
  `sort` int NOT NULL DEFAULT '0' COMMENT '排序',
  `status` tinyint NOT NULL DEFAULT '0' COMMENT '状态',
  `creator` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT '0' COMMENT '租户编号',
  PRIMARY KEY (`id`),
  KEY `idx_work_inheritor` (`inheritor_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='传承人作品表';

CREATE TABLE IF NOT EXISTS `inherit_inheritor_project_relation` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `inheritor_id` bigint NOT NULL COMMENT '传承人编号',
  `project_id` bigint NOT NULL COMMENT '非遗项目编号（逻辑关联）',
  `is_primary` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否主项目',
  `sort` int NOT NULL DEFAULT '0' COMMENT '排序',
  `creator` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT '0' COMMENT '租户编号',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_inheritor_project` (`inheritor_id`,`project_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='传承人与非遗项目关系表';

CREATE TABLE IF NOT EXISTS `inherit_inheritor_follow` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `user_id` bigint NOT NULL COMMENT '用户编号（逻辑关联）',
  `inheritor_id` bigint NOT NULL COMMENT '传承人编号',
  `creator` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT '0' COMMENT '租户编号',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_inheritor` (`user_id`,`inheritor_id`),
  KEY `idx_follow_inheritor` (`inheritor_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='传承人关注表';

CREATE TABLE IF NOT EXISTS `inherit_inheritor_product_relation` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `inheritor_id` bigint NOT NULL COMMENT '传承人编号',
  `spu_id` bigint NOT NULL COMMENT '商品 SPU 编号（逻辑关联）',
  `is_representative` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否代表商品',
  `sort` int NOT NULL DEFAULT '0' COMMENT '排序',
  `status` tinyint NOT NULL DEFAULT '1' COMMENT '状态：1启用，0停用',
  `creator` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT '',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updater` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT '',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` bit(1) NOT NULL DEFAULT b'0',
  `tenant_id` bigint NOT NULL DEFAULT '0',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_inheritor_spu` (`inheritor_id`,`spu_id`),
  KEY `idx_product_relation_inheritor` (`inheritor_id`),
  KEY `idx_product_relation_spu` (`spu_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='传承人与商品关系表';

CREATE TABLE IF NOT EXISTS `inherit_inheritor_service_relation` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `inheritor_id` bigint NOT NULL COMMENT '传承人编号',
  `service_id` bigint NOT NULL COMMENT '非遗服务编号（逻辑关联）',
  `is_representative` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否代表服务',
  `sort` int NOT NULL DEFAULT '0' COMMENT '排序',
  `status` tinyint NOT NULL DEFAULT '1' COMMENT '状态：1启用，0停用',
  `creator` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT '',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updater` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT '',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` bit(1) NOT NULL DEFAULT b'0',
  `tenant_id` bigint NOT NULL DEFAULT '0',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_inheritor_service` (`inheritor_id`,`service_id`),
  KEY `idx_service_relation_inheritor` (`inheritor_id`),
  KEY `idx_service_relation_service` (`service_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='传承人与非遗服务关系表';

INSERT INTO `system_dict_type` (`name`,`type`,`status`,`remark`,`creator`,`create_time`,`updater`,`update_time`,`deleted`)
SELECT '传承人级别','inherit_inheritor_level',0,'传承人级别/身份','admin',NOW(),'admin',NOW(),b'0'
WHERE NOT EXISTS (SELECT 1 FROM `system_dict_type` WHERE `type`='inherit_inheritor_level' AND `deleted`=b'0');
INSERT INTO `system_dict_type` (`name`,`type`,`status`,`remark`,`creator`,`create_time`,`updater`,`update_time`,`deleted`)
SELECT '荣誉/资质类型','inherit_qualification_type',0,'传承人荣誉/资质类型','admin',NOW(),'admin',NOW(),b'0'
WHERE NOT EXISTS (SELECT 1 FROM `system_dict_type` WHERE `type`='inherit_qualification_type' AND `deleted`=b'0');

INSERT INTO `system_dict_data` (`sort`,`label`,`value`,`dict_type`,`status`,`color_type`,`css_class`,`remark`,`creator`,`create_time`,`updater`,`update_time`,`deleted`)
SELECT 1,'国家级代表性传承人','国家级代表性传承人','inherit_inheritor_level',0,'danger','',NULL,'admin',NOW(),'admin',NOW(),b'0' WHERE NOT EXISTS (SELECT 1 FROM `system_dict_data` WHERE `dict_type`='inherit_inheritor_level' AND `value`='国家级代表性传承人' AND `deleted`=b'0');
INSERT INTO `system_dict_data` (`sort`,`label`,`value`,`dict_type`,`status`,`color_type`,`css_class`,`remark`,`creator`,`create_time`,`updater`,`update_time`,`deleted`)
SELECT 2,'省级代表性传承人','省级代表性传承人','inherit_inheritor_level',0,'warning','',NULL,'admin',NOW(),'admin',NOW(),b'0' WHERE NOT EXISTS (SELECT 1 FROM `system_dict_data` WHERE `dict_type`='inherit_inheritor_level' AND `value`='省级代表性传承人' AND `deleted`=b'0');
INSERT INTO `system_dict_data` (`sort`,`label`,`value`,`dict_type`,`status`,`color_type`,`css_class`,`remark`,`creator`,`create_time`,`updater`,`update_time`,`deleted`)
SELECT 3,'市级代表性传承人','市级代表性传承人','inherit_inheritor_level',0,'primary','',NULL,'admin',NOW(),'admin',NOW(),b'0' WHERE NOT EXISTS (SELECT 1 FROM `system_dict_data` WHERE `dict_type`='inherit_inheritor_level' AND `value`='市级代表性传承人' AND `deleted`=b'0');
INSERT INTO `system_dict_data` (`sort`,`label`,`value`,`dict_type`,`status`,`color_type`,`css_class`,`remark`,`creator`,`create_time`,`updater`,`update_time`,`deleted`)
SELECT 4,'区县级代表性传承人','区县级代表性传承人','inherit_inheritor_level',0,'info','',NULL,'admin',NOW(),'admin',NOW(),b'0' WHERE NOT EXISTS (SELECT 1 FROM `system_dict_data` WHERE `dict_type`='inherit_inheritor_level' AND `value`='区县级代表性传承人' AND `deleted`=b'0');
INSERT INTO `system_dict_data` (`sort`,`label`,`value`,`dict_type`,`status`,`color_type`,`css_class`,`remark`,`creator`,`create_time`,`updater`,`update_time`,`deleted`)
SELECT 1,'荣誉','荣誉','inherit_qualification_type',0,'primary','',NULL,'admin',NOW(),'admin',NOW(),b'0' WHERE NOT EXISTS (SELECT 1 FROM `system_dict_data` WHERE `dict_type`='inherit_qualification_type' AND `value`='荣誉' AND `deleted`=b'0');
INSERT INTO `system_dict_data` (`sort`,`label`,`value`,`dict_type`,`status`,`color_type`,`css_class`,`remark`,`creator`,`create_time`,`updater`,`update_time`,`deleted`)
SELECT 2,'资质','资质','inherit_qualification_type',0,'success','',NULL,'admin',NOW(),'admin',NOW(),b'0' WHERE NOT EXISTS (SELECT 1 FROM `system_dict_data` WHERE `dict_type`='inherit_qualification_type' AND `value`='资质' AND `deleted`=b'0');
INSERT INTO `system_dict_data` (`sort`,`label`,`value`,`dict_type`,`status`,`color_type`,`css_class`,`remark`,`creator`,`create_time`,`updater`,`update_time`,`deleted`)
SELECT 3,'代表性传承人身份','代表性传承人身份','inherit_qualification_type',0,'warning','',NULL,'admin',NOW(),'admin',NOW(),b'0' WHERE NOT EXISTS (SELECT 1 FROM `system_dict_data` WHERE `dict_type`='inherit_qualification_type' AND `value`='代表性传承人身份' AND `deleted`=b'0');
INSERT INTO `system_dict_data` (`sort`,`label`,`value`,`dict_type`,`status`,`color_type`,`css_class`,`remark`,`creator`,`create_time`,`updater`,`update_time`,`deleted`)
SELECT 4,'获奖','获奖','inherit_qualification_type',0,'danger','',NULL,'admin',NOW(),'admin',NOW(),b'0' WHERE NOT EXISTS (SELECT 1 FROM `system_dict_data` WHERE `dict_type`='inherit_qualification_type' AND `value`='获奖' AND `deleted`=b'0');
INSERT INTO `system_dict_data` (`sort`,`label`,`value`,`dict_type`,`status`,`color_type`,`css_class`,`remark`,`creator`,`create_time`,`updater`,`update_time`,`deleted`)
SELECT 5,'证书','证书','inherit_qualification_type',0,'info','',NULL,'admin',NOW(),'admin',NOW(),b'0' WHERE NOT EXISTS (SELECT 1 FROM `system_dict_data` WHERE `dict_type`='inherit_qualification_type' AND `value`='证书' AND `deleted`=b'0');
