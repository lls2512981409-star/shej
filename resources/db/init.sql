-- ============================================================
-- 畜牧养殖管理系统 数据库初始化脚本
-- MySQL 8.0+ / InnoDB / utf8mb4
-- ============================================================

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

CREATE DATABASE IF NOT EXISTS `livestock`
  DEFAULT CHARACTER SET utf8mb4
  COLLATE utf8mb4_general_ci;

USE `livestock`;

-- ============================================================
-- 1. 基础信息模块 (6 tables)
-- ============================================================

-- 1.1 养殖场
DROP TABLE IF EXISTS `base_farm`;
CREATE TABLE `base_farm` (
  `id`             BIGINT       NOT NULL AUTO_INCREMENT,
  `farm_name`      VARCHAR(100) NOT NULL COMMENT '养殖场名称',
  `address`        VARCHAR(255) DEFAULT NULL COMMENT '地址',
  `breed_category` VARCHAR(50)  DEFAULT NULL COMMENT '养殖品类',
  `scale`          INT          DEFAULT NULL COMMENT '规模(头/只)',
  `contact`        VARCHAR(50)  DEFAULT NULL COMMENT '联系人',
  `status`         TINYINT      NOT NULL DEFAULT 1 COMMENT '状态 1-启用 0-停用',
  `remark`         VARCHAR(500) DEFAULT NULL,
  `create_time`    DATETIME     DEFAULT CURRENT_TIMESTAMP,
  `update_time`    DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted`        TINYINT      NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='养殖场';

-- 1.2 畜禽档案
DROP TABLE IF EXISTS `base_livestock`;
CREATE TABLE `base_livestock` (
  `id`             BIGINT        NOT NULL AUTO_INCREMENT,
  `ear_tag`        VARCHAR(50)   NOT NULL COMMENT '耳标号',
  `batch_id`       BIGINT        DEFAULT NULL COMMENT '批次ID',
  `breed`          VARCHAR(50)   DEFAULT NULL COMMENT '品种',
  `species`        VARCHAR(50)   DEFAULT NULL COMMENT '畜种',
  `farm_id`        BIGINT        DEFAULT NULL COMMENT '养殖场ID',
  `entry_time`     DATETIME      DEFAULT NULL COMMENT '入栏时间',
  `initial_weight` DECIMAL(10,2) DEFAULT NULL COMMENT '入栏体重(kg)',
  `source`         VARCHAR(100)  DEFAULT NULL COMMENT '来源',
  `status`         VARCHAR(20)   NOT NULL DEFAULT '在栏' COMMENT '状态: 在栏/出栏/淘汰/死亡',
  `create_time`    DATETIME      DEFAULT CURRENT_TIMESTAMP,
  `update_time`    DATETIME      DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted`        TINYINT       NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_ear_tag` (`ear_tag`),
  KEY `idx_batch_id` (`batch_id`),
  KEY `idx_farm_id`  (`farm_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='畜禽档案';

-- 1.3 人员档案
DROP TABLE IF EXISTS `base_employee`;
CREATE TABLE `base_employee` (
  `id`          BIGINT      NOT NULL AUTO_INCREMENT,
  `emp_name`    VARCHAR(50) NOT NULL COMMENT '姓名',
  `gender`      VARCHAR(10) DEFAULT NULL COMMENT '性别',
  `phone`       VARCHAR(20) DEFAULT NULL,
  `id_card`     VARCHAR(20) DEFAULT NULL COMMENT '身份证号',
  `position`    VARCHAR(50) DEFAULT NULL COMMENT '岗位',
  `farm_id`     BIGINT      DEFAULT NULL COMMENT '所属养殖场',
  `user_id`     BIGINT      DEFAULT NULL COMMENT '关联系统用户',
  `status`      TINYINT     NOT NULL DEFAULT 1,
  `entry_date`  DATE        DEFAULT NULL COMMENT '入职日期',
  `create_time` DATETIME    DEFAULT CURRENT_TIMESTAMP,
  `update_time` DATETIME    DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted`     TINYINT     NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  KEY `idx_farm_id` (`farm_id`),
  KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='人员档案';

-- 1.4 供应商/客户
DROP TABLE IF EXISTS `base_partner`;
CREATE TABLE `base_partner` (
  `id`              BIGINT       NOT NULL AUTO_INCREMENT,
  `partner_name`    VARCHAR(100) NOT NULL COMMENT '名称',
  `partner_type`    VARCHAR(20)  DEFAULT NULL COMMENT '类型: 供应商/客户/两者',
  `category`        VARCHAR(50)  DEFAULT NULL COMMENT '分类',
  `contact`         VARCHAR(50)  DEFAULT NULL COMMENT '联系人',
  `phone`           VARCHAR(20)  DEFAULT NULL,
  `address`         VARCHAR(255) DEFAULT NULL,
  `credit_level`    VARCHAR(20)  DEFAULT NULL COMMENT '信用等级',
  `settlement_type` VARCHAR(50)  DEFAULT NULL COMMENT '结算方式',
  `status`          TINYINT      NOT NULL DEFAULT 1,
  `create_time`     DATETIME     DEFAULT CURRENT_TIMESTAMP,
  `update_time`     DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted`         TINYINT      NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='供应商/客户';

-- 1.5 数据字典类型
DROP TABLE IF EXISTS `base_dict_type`;
CREATE TABLE `base_dict_type` (
  `id`          BIGINT       NOT NULL AUTO_INCREMENT,
  `dict_name`   VARCHAR(100) NOT NULL COMMENT '字典名称',
  `dict_code`   VARCHAR(50)  NOT NULL COMMENT '字典编码',
  `status`      TINYINT      NOT NULL DEFAULT 1,
  `remark`      VARCHAR(500) DEFAULT NULL,
  `create_time` DATETIME     DEFAULT CURRENT_TIMESTAMP,
  `update_time` DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted`     TINYINT      NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_dict_code` (`dict_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='数据字典类型';

-- 1.6 数据字典值
DROP TABLE IF EXISTS `base_dict_data`;
CREATE TABLE `base_dict_data` (
  `id`           BIGINT       NOT NULL AUTO_INCREMENT,
  `dict_type_id` BIGINT       NOT NULL COMMENT '字典类型ID',
  `label`        VARCHAR(100) NOT NULL COMMENT '显示标签',
  `value`        VARCHAR(100) NOT NULL COMMENT '值',
  `sort`         INT          NOT NULL DEFAULT 0 COMMENT '排序',
  `status`       TINYINT      NOT NULL DEFAULT 1,
  `remark`       VARCHAR(500) DEFAULT NULL,
  `create_time`  DATETIME     DEFAULT CURRENT_TIMESTAMP,
  `update_time`  DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted`      TINYINT      NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  KEY `idx_dict_type_id` (`dict_type_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='数据字典值';

-- ============================================================
-- 2. 养殖生产模块 (6 tables)
-- ============================================================

-- 2.1 养殖批次
DROP TABLE IF EXISTS `breed_batch`;
CREATE TABLE `breed_batch` (
  `id`               BIGINT      NOT NULL AUTO_INCREMENT,
  `batch_no`         VARCHAR(50) NOT NULL COMMENT '批次号',
  `farm_id`          BIGINT      DEFAULT NULL,
  `species`          VARCHAR(50) DEFAULT NULL COMMENT '畜种',
  `breed`            VARCHAR(50) DEFAULT NULL COMMENT '品种',
  `entry_date`       DATE        DEFAULT NULL COMMENT '入栏日期',
  `planned_out_date` DATE        DEFAULT NULL COMMENT '计划出栏日期',
  `quantity`         INT         DEFAULT NULL COMMENT '数量',
  `status`           VARCHAR(20) NOT NULL DEFAULT '养殖中' COMMENT '状态: 养殖中/已出栏/已关闭',
  `create_time`      DATETIME    DEFAULT CURRENT_TIMESTAMP,
  `update_time`      DATETIME    DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted`          TINYINT     NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_batch_no` (`batch_no`),
  KEY `idx_farm_id` (`farm_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='养殖批次';

-- 2.2 饲喂记录
DROP TABLE IF EXISTS `breed_feed`;
CREATE TABLE `breed_feed` (
  `id`              BIGINT        NOT NULL AUTO_INCREMENT,
  `batch_id`        BIGINT        NOT NULL COMMENT '批次ID',
  `feed_date`       DATE          NOT NULL COMMENT '饲喂日期',
  `feed_type`       VARCHAR(50)   DEFAULT NULL COMMENT '饲料类型',
  `feed_amount`     DECIMAL(10,2) DEFAULT NULL COMMENT '饲喂量(kg)',
  `standard_amount` DECIMAL(10,2) DEFAULT NULL COMMENT '标准量(kg)',
  `operator_id`     BIGINT        DEFAULT NULL COMMENT '操作人',
  `remark`          VARCHAR(500)  DEFAULT NULL,
  `create_time`     DATETIME      DEFAULT CURRENT_TIMESTAMP,
  `update_time`     DATETIME      DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted`         TINYINT       NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  KEY `idx_batch_id`  (`batch_id`),
  KEY `idx_feed_date` (`feed_date`),
  KEY `idx_operator_id` (`operator_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='饲喂记录';

-- 2.3 生长发育记录
DROP TABLE IF EXISTS `breed_growth`;
CREATE TABLE `breed_growth` (
  `id`            BIGINT        NOT NULL AUTO_INCREMENT,
  `livestock_id`  BIGINT        DEFAULT NULL COMMENT '畜禽ID',
  `batch_id`      BIGINT        DEFAULT NULL COMMENT '批次ID',
  `record_date`   DATE          NOT NULL COMMENT '记录日期',
  `weight`        DECIMAL(10,2) DEFAULT NULL COMMENT '体重(kg)',
  `body_length`   DECIMAL(10,2) DEFAULT NULL COMMENT '体长(cm)',
  `health_status` VARCHAR(50)   DEFAULT NULL COMMENT '健康状态',
  `recorder_id`   BIGINT        DEFAULT NULL COMMENT '记录人',
  `create_time`   DATETIME      DEFAULT CURRENT_TIMESTAMP,
  `update_time`   DATETIME      DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted`       TINYINT       NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  KEY `idx_livestock_id` (`livestock_id`),
  KEY `idx_batch_id`     (`batch_id`),
  KEY `idx_recorder_id`  (`recorder_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='生长发育记录';

-- 2.4 存栏快照
DROP TABLE IF EXISTS `breed_stock`;
CREATE TABLE `breed_stock` (
  `id`               BIGINT       NOT NULL AUTO_INCREMENT,
  `batch_id`         BIGINT       DEFAULT NULL,
  `farm_id`          BIGINT       DEFAULT NULL,
  `snapshot_date`    DATE         NOT NULL COMMENT '快照日期',
  `stock_count`      INT          DEFAULT NULL COMMENT '存栏数',
  `survival_rate`    DECIMAL(5,2) DEFAULT NULL COMMENT '存活率(%)',
  `elimination_rate` DECIMAL(5,2) DEFAULT NULL COMMENT '淘汰率(%)',
  `create_time`      DATETIME     DEFAULT CURRENT_TIMESTAMP,
  `update_time`      DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted`          TINYINT      NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  KEY `idx_batch_id` (`batch_id`),
  KEY `idx_farm_id`  (`farm_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='存栏快照';

-- 2.5 出栏记录
DROP TABLE IF EXISTS `breed_outgoing`;
CREATE TABLE `breed_outgoing` (
  `id`           BIGINT        NOT NULL AUTO_INCREMENT,
  `batch_id`     BIGINT        DEFAULT NULL,
  `livestock_id` BIGINT        DEFAULT NULL,
  `ear_tag`      VARCHAR(50)   DEFAULT NULL,
  `out_date`     DATE          DEFAULT NULL COMMENT '出栏日期',
  `out_weight`   DECIMAL(10,2) DEFAULT NULL COMMENT '出栏体重(kg)',
  `out_quantity` INT           DEFAULT NULL COMMENT '出栏数量',
  `buyer_id`     BIGINT        DEFAULT NULL COMMENT '买方ID',
  `unit_price`   DECIMAL(10,2) DEFAULT NULL COMMENT '单价',
  `total_price`  DECIMAL(12,2) DEFAULT NULL COMMENT '总价',
  `operator_id`  BIGINT        DEFAULT NULL,
  `create_time`  DATETIME      DEFAULT CURRENT_TIMESTAMP,
  `update_time`  DATETIME      DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted`      TINYINT       NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  KEY `idx_batch_id`     (`batch_id`),
  KEY `idx_livestock_id` (`livestock_id`),
  KEY `idx_buyer_id`     (`buyer_id`),
  KEY `idx_out_date`     (`out_date`),
  KEY `idx_operator_id`  (`operator_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='出栏记录';

-- 2.6 淘汰/无害化处理
DROP TABLE IF EXISTS `breed_elimination`;
CREATE TABLE `breed_elimination` (
  `id`              BIGINT       NOT NULL AUTO_INCREMENT,
  `livestock_id`    BIGINT       DEFAULT NULL,
  `ear_tag`         VARCHAR(50)  DEFAULT NULL,
  `batch_id`        BIGINT       DEFAULT NULL,
  `reason`          VARCHAR(200) DEFAULT NULL COMMENT '淘汰原因',
  `disposal_method` VARCHAR(50)  DEFAULT NULL COMMENT '处理方式',
  `disposal_date`   DATE         DEFAULT NULL COMMENT '处理日期',
  `operator_id`     BIGINT       DEFAULT NULL,
  `image_url`       VARCHAR(500) DEFAULT NULL COMMENT '图片凭证',
  `create_time`     DATETIME     DEFAULT CURRENT_TIMESTAMP,
  `update_time`     DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted`         TINYINT      NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  KEY `idx_livestock_id` (`livestock_id`),
  KEY `idx_batch_id`     (`batch_id`),
  KEY `idx_operator_id`  (`operator_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='淘汰/无害化处理';

-- ============================================================
-- 3. 疫病防疫模块 (6 tables)
-- ============================================================

-- 3.1 免疫计划
DROP TABLE IF EXISTS `epi_immune_plan`;
CREATE TABLE `epi_immune_plan` (
  `id`           BIGINT       NOT NULL AUTO_INCREMENT,
  `species`      VARCHAR(50)  NOT NULL COMMENT '畜种',
  `stage`        VARCHAR(50)  DEFAULT NULL COMMENT '阶段',
  `vaccine_type` VARCHAR(100) DEFAULT NULL COMMENT '疫苗类型',
  `immune_day`   INT          DEFAULT NULL COMMENT '免疫日龄(天)',
  `dose`         VARCHAR(50)  DEFAULT NULL COMMENT '剂量',
  `remark`       VARCHAR(500) DEFAULT NULL,
  `create_time`  DATETIME     DEFAULT CURRENT_TIMESTAMP,
  `update_time`  DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted`      TINYINT      NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='免疫计划';

-- 3.2 免疫记录
DROP TABLE IF EXISTS `epi_immune`;
CREATE TABLE `epi_immune` (
  `id`               BIGINT       NOT NULL AUTO_INCREMENT,
  `livestock_id`     BIGINT       DEFAULT NULL,
  `batch_id`         BIGINT       DEFAULT NULL,
  `ear_tag`          VARCHAR(50)  DEFAULT NULL,
  `vaccine_type`     VARCHAR(100) DEFAULT NULL,
  `dose`             VARCHAR(50)  DEFAULT NULL,
  `immune_date`      DATE         DEFAULT NULL COMMENT '免疫日期',
  `next_immune_date` DATE         DEFAULT NULL COMMENT '下次免疫日期',
  `operator_id`      BIGINT       DEFAULT NULL,
  `result`           VARCHAR(50)  DEFAULT NULL COMMENT '免疫结果',
  `remark`           VARCHAR(500) DEFAULT NULL,
  `create_time`      DATETIME     DEFAULT CURRENT_TIMESTAMP,
  `update_time`      DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted`          TINYINT      NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  KEY `idx_livestock_id`     (`livestock_id`),
  KEY `idx_batch_id`         (`batch_id`),
  KEY `idx_next_immune_date` (`next_immune_date`),
  KEY `idx_operator_id`      (`operator_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='免疫记录';

-- 3.3 消毒/驱虫
DROP TABLE IF EXISTS `epi_disinfect`;
CREATE TABLE `epi_disinfect` (
  `id`          BIGINT       NOT NULL AUTO_INCREMENT,
  `farm_id`     BIGINT       DEFAULT NULL,
  `type`        VARCHAR(20)  NOT NULL COMMENT '类型: 消毒/驱虫',
  `drug_name`   VARCHAR(100) DEFAULT NULL COMMENT '药品名称',
  `method`      VARCHAR(100) DEFAULT NULL COMMENT '方式',
  `record_date` DATE         DEFAULT NULL COMMENT '记录日期',
  `operator_id` BIGINT       DEFAULT NULL,
  `remark`      VARCHAR(500) DEFAULT NULL,
  `create_time` DATETIME     DEFAULT CURRENT_TIMESTAMP,
  `update_time` DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted`     TINYINT      NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  KEY `idx_farm_id`     (`farm_id`),
  KEY `idx_operator_id` (`operator_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='消毒/驱虫';

-- 3.4 疾病诊疗
DROP TABLE IF EXISTS `epi_disease`;
CREATE TABLE `epi_disease` (
  `id`           BIGINT       NOT NULL AUTO_INCREMENT,
  `livestock_id` BIGINT       DEFAULT NULL,
  `ear_tag`      VARCHAR(50)  DEFAULT NULL,
  `batch_id`     BIGINT       DEFAULT NULL,
  `onset_date`   DATE         DEFAULT NULL COMMENT '发病日期',
  `symptoms`     VARCHAR(500) DEFAULT NULL COMMENT '症状',
  `diagnosis`    VARCHAR(200) DEFAULT NULL COMMENT '诊断结果',
  `treatment`    VARCHAR(500) DEFAULT NULL COMMENT '治疗方案',
  `drug_name`    VARCHAR(100) DEFAULT NULL COMMENT '用药名称',
  `drug_dose`    VARCHAR(50)  DEFAULT NULL COMMENT '用药剂量',
  `cure_status`  VARCHAR(20)  DEFAULT NULL COMMENT '治愈状态',
  `doctor_id`    BIGINT       DEFAULT NULL COMMENT '兽医ID',
  `create_time`  DATETIME     DEFAULT CURRENT_TIMESTAMP,
  `update_time`  DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted`      TINYINT      NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  KEY `idx_livestock_id` (`livestock_id`),
  KEY `idx_batch_id`     (`batch_id`),
  KEY `idx_doctor_id`    (`doctor_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='疾病诊疗';

-- 3.5 抗体检测
DROP TABLE IF EXISTS `epi_antibody`;
CREATE TABLE `epi_antibody` (
  `id`             BIGINT       NOT NULL AUTO_INCREMENT,
  `livestock_id`   BIGINT       DEFAULT NULL,
  `batch_id`       BIGINT       DEFAULT NULL,
  `test_date`      DATE         DEFAULT NULL COMMENT '检测日期',
  `test_item`      VARCHAR(100) DEFAULT NULL COMMENT '检测项目',
  `result`         VARCHAR(100) DEFAULT NULL COMMENT '检测结果',
  `standard_level` VARCHAR(100) DEFAULT NULL COMMENT '标准值',
  `is_qualified`   TINYINT      DEFAULT NULL COMMENT '是否合格 1-合格 0-不合格',
  `remark`         VARCHAR(500) DEFAULT NULL,
  `create_time`    DATETIME     DEFAULT CURRENT_TIMESTAMP,
  `update_time`    DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted`        TINYINT      NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  KEY `idx_livestock_id` (`livestock_id`),
  KEY `idx_batch_id`     (`batch_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='抗体检测';

-- 3.6 疫情上报
DROP TABLE IF EXISTS `epi_epidemic_report`;
CREATE TABLE `epi_epidemic_report` (
  `id`          BIGINT       NOT NULL AUTO_INCREMENT,
  `farm_id`     BIGINT       DEFAULT NULL,
  `batch_id`    BIGINT       DEFAULT NULL,
  `report_date` DATE         DEFAULT NULL COMMENT '上报日期',
  `scope`       VARCHAR(200) DEFAULT NULL COMMENT '波及范围',
  `symptoms`    VARCHAR(500) DEFAULT NULL COMMENT '症状描述',
  `measure`     VARCHAR(500) DEFAULT NULL COMMENT '处置措施',
  `reporter_id` BIGINT       DEFAULT NULL COMMENT '上报人',
  `status`      VARCHAR(20)  NOT NULL DEFAULT '待处理' COMMENT '状态',
  `create_time` DATETIME     DEFAULT CURRENT_TIMESTAMP,
  `update_time` DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted`     TINYINT      NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  KEY `idx_farm_id`     (`farm_id`),
  KEY `idx_batch_id`    (`batch_id`),
  KEY `idx_reporter_id` (`reporter_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='疫情上报';

-- ============================================================
-- 4. 物资仓储模块 (5 tables)
-- ============================================================

-- 4.1 物资档案
DROP TABLE IF EXISTS `wh_material`;
CREATE TABLE `wh_material` (
  `id`              BIGINT        NOT NULL AUTO_INCREMENT,
  `material_code`   VARCHAR(50)   NOT NULL COMMENT '物资编码',
  `material_name`   VARCHAR(100)  NOT NULL COMMENT '物资名称',
  `category`        VARCHAR(50)   DEFAULT NULL COMMENT '大类',
  `sub_category`    VARCHAR(50)   DEFAULT NULL COMMENT '小类',
  `unit`            VARCHAR(20)   DEFAULT NULL COMMENT '计量单位',
  `spec`            VARCHAR(100)  DEFAULT NULL COMMENT '规格',
  `shelf_life_days` INT           DEFAULT NULL COMMENT '保质期(天)',
  `min_stock`       DECIMAL(10,2) DEFAULT NULL COMMENT '最低库存',
  `max_stock`       DECIMAL(10,2) DEFAULT NULL COMMENT '最高库存',
  `create_time`     DATETIME      DEFAULT CURRENT_TIMESTAMP,
  `update_time`     DATETIME      DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted`         TINYINT       NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_material_code` (`material_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='物资档案';

-- 4.2 采购入库单
DROP TABLE IF EXISTS `wh_purchase_order`;
CREATE TABLE `wh_purchase_order` (
  `id`            BIGINT        NOT NULL AUTO_INCREMENT,
  `order_no`      VARCHAR(50)   NOT NULL COMMENT '单号',
  `supplier_id`   BIGINT        DEFAULT NULL COMMENT '供应商',
  `material_id`   BIGINT        DEFAULT NULL COMMENT '物资',
  `quantity`      DECIMAL(10,2) DEFAULT NULL,
  `unit_price`    DECIMAL(10,2) DEFAULT NULL,
  `total_amount`  DECIMAL(12,2) DEFAULT NULL,
  `purchase_date` DATE          DEFAULT NULL COMMENT '采购日期',
  `inspector`     VARCHAR(50)   DEFAULT NULL COMMENT '验收人',
  `qc_result`     VARCHAR(20)   DEFAULT NULL COMMENT '质检结果',
  `status`        VARCHAR(20)   NOT NULL DEFAULT '待入库' COMMENT '状态: 待入库/已入库/退货',
  `create_time`   DATETIME      DEFAULT CURRENT_TIMESTAMP,
  `update_time`   DATETIME      DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted`       TINYINT       NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  KEY `idx_supplier_id` (`supplier_id`),
  KEY `idx_material_id` (`material_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='采购入库单';

-- 4.3 库存台账
DROP TABLE IF EXISTS `wh_stock`;
CREATE TABLE `wh_stock` (
  `id`                 BIGINT        NOT NULL AUTO_INCREMENT,
  `material_id`        BIGINT        NOT NULL COMMENT '物资ID',
  `warehouse_location` VARCHAR(100)  DEFAULT NULL COMMENT '库位',
  `quantity`           DECIMAL(10,2) NOT NULL DEFAULT 0 COMMENT '数量',
  `production_date`    DATE          DEFAULT NULL COMMENT '生产日期',
  `expiry_date`        DATE          DEFAULT NULL COMMENT '过期日期',
  `last_update_time`   DATETIME      DEFAULT NULL COMMENT '最后更新时间',
  `create_time`        DATETIME      DEFAULT CURRENT_TIMESTAMP,
  `update_time`        DATETIME      DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted`            TINYINT       NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  KEY `idx_material_id` (`material_id`),
  KEY `idx_expiry_date` (`expiry_date`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='库存台账';

-- 4.4 领用出库
DROP TABLE IF EXISTS `wh_requisition`;
CREATE TABLE `wh_requisition` (
  `id`           BIGINT        NOT NULL AUTO_INCREMENT,
  `req_no`       VARCHAR(50)   NOT NULL COMMENT '领用单号',
  `material_id`  BIGINT        DEFAULT NULL,
  `quantity`     DECIMAL(10,2) DEFAULT NULL,
  `purpose`      VARCHAR(200)  DEFAULT NULL COMMENT '用途',
  `batch_id`     BIGINT        DEFAULT NULL COMMENT '关联批次',
  `applicant_id` BIGINT        DEFAULT NULL COMMENT '申请人',
  `approver_id`  BIGINT        DEFAULT NULL COMMENT '审批人',
  `status`       VARCHAR(20)   NOT NULL DEFAULT '待审批' COMMENT '状态: 待审批/已审批/已出库/已拒绝',
  `req_date`     DATE          DEFAULT NULL COMMENT '领用日期',
  `create_time`  DATETIME      DEFAULT CURRENT_TIMESTAMP,
  `update_time`  DATETIME      DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted`      TINYINT       NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  KEY `idx_material_id`  (`material_id`),
  KEY `idx_batch_id`     (`batch_id`),
  KEY `idx_applicant_id` (`applicant_id`),
  KEY `idx_approver_id`  (`approver_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='领用出库';

-- 4.5 盘点记录
DROP TABLE IF EXISTS `wh_inventory_check`;
CREATE TABLE `wh_inventory_check` (
  `id`              BIGINT        NOT NULL AUTO_INCREMENT,
  `check_date`      DATE          DEFAULT NULL COMMENT '盘点日期',
  `material_id`     BIGINT        DEFAULT NULL,
  `book_quantity`   DECIMAL(10,2) DEFAULT NULL COMMENT '账面数量',
  `actual_quantity` DECIMAL(10,2) DEFAULT NULL COMMENT '实际数量',
  `diff_quantity`   DECIMAL(10,2) DEFAULT NULL COMMENT '差异数量',
  `diff_reason`     VARCHAR(200)  DEFAULT NULL COMMENT '差异原因',
  `operator_id`     BIGINT        DEFAULT NULL,
  `create_time`     DATETIME      DEFAULT CURRENT_TIMESTAMP,
  `update_time`     DATETIME      DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted`         TINYINT       NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  KEY `idx_material_id` (`material_id`),
  KEY `idx_operator_id` (`operator_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='盘点记录';

-- ============================================================
-- 5. 销售采购模块 (3 tables)
-- ============================================================

-- 5.1 销售订单
DROP TABLE IF EXISTS `trade_sale_order`;
CREATE TABLE `trade_sale_order` (
  `id`              BIGINT        NOT NULL AUTO_INCREMENT,
  `order_no`        VARCHAR(50)   NOT NULL COMMENT '订单号',
  `batch_id`        BIGINT        DEFAULT NULL,
  `buyer_id`        BIGINT        DEFAULT NULL COMMENT '买方',
  `quantity`        INT           DEFAULT NULL,
  `weight`          DECIMAL(10,2) DEFAULT NULL COMMENT '重量(kg)',
  `unit_price`      DECIMAL(10,2) DEFAULT NULL,
  `total_amount`    DECIMAL(12,2) DEFAULT NULL,
  `settlement_type` VARCHAR(50)   DEFAULT NULL COMMENT '结算方式',
  `payment_status`  VARCHAR(20)   NOT NULL DEFAULT '未结算' COMMENT '结算状态',
  `order_date`      DATE          DEFAULT NULL,
  `create_time`     DATETIME      DEFAULT CURRENT_TIMESTAMP,
  `update_time`     DATETIME      DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted`         TINYINT       NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  KEY `idx_batch_id` (`batch_id`),
  KEY `idx_buyer_id` (`buyer_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='销售订单';

-- 5.2 采购订单
DROP TABLE IF EXISTS `trade_purchase_order`;
CREATE TABLE `trade_purchase_order` (
  `id`              BIGINT        NOT NULL AUTO_INCREMENT,
  `order_no`        VARCHAR(50)   NOT NULL COMMENT '订单号',
  `supplier_id`     BIGINT        DEFAULT NULL COMMENT '供应商',
  `material_id`     BIGINT        DEFAULT NULL COMMENT '物资',
  `quantity`        DECIMAL(10,2) DEFAULT NULL,
  `estimated_price` DECIMAL(10,2) DEFAULT NULL COMMENT '预估价格',
  `actual_price`    DECIMAL(10,2) DEFAULT NULL COMMENT '实际价格',
  `status`          VARCHAR(20)   NOT NULL DEFAULT '待审批' COMMENT '状态',
  `order_date`      DATE          DEFAULT NULL,
  `approver_id`     BIGINT        DEFAULT NULL COMMENT '审批人',
  `create_time`     DATETIME      DEFAULT CURRENT_TIMESTAMP,
  `update_time`     DATETIME      DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted`         TINYINT       NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  KEY `idx_supplier_id` (`supplier_id`),
  KEY `idx_material_id` (`material_id`),
  KEY `idx_approver_id` (`approver_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='采购订单';

-- 5.3 结算记录
DROP TABLE IF EXISTS `trade_settlement`;
CREATE TABLE `trade_settlement` (
  `id`               BIGINT        NOT NULL AUTO_INCREMENT,
  `related_order_id` BIGINT        DEFAULT NULL COMMENT '关联订单ID',
  `related_type`     VARCHAR(20)   DEFAULT NULL COMMENT '关联类型: 销售/采购',
  `amount`           DECIMAL(12,2) DEFAULT NULL,
  `payment_method`   VARCHAR(50)   DEFAULT NULL COMMENT '支付方式',
  `payment_date`     DATE          DEFAULT NULL COMMENT '支付日期',
  `operator_id`      BIGINT        DEFAULT NULL,
  `remark`           VARCHAR(500)  DEFAULT NULL,
  `create_time`      DATETIME      DEFAULT CURRENT_TIMESTAMP,
  `update_time`      DATETIME      DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted`          TINYINT       NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  KEY `idx_related_order_id` (`related_order_id`),
  KEY `idx_operator_id`      (`operator_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='结算记录';

-- ============================================================
-- 6. 财务模块 (3 tables)
-- ============================================================

-- 6.1 成本核算
DROP TABLE IF EXISTS `fin_cost`;
CREATE TABLE `fin_cost` (
  `id`          BIGINT        NOT NULL AUTO_INCREMENT,
  `batch_id`    BIGINT        DEFAULT NULL,
  `cost_type`   VARCHAR(50)   DEFAULT NULL COMMENT '成本类型',
  `amount`      DECIMAL(12,2) DEFAULT NULL,
  `period`      VARCHAR(20)   DEFAULT NULL COMMENT '期间(如 2026-03)',
  `remark`      VARCHAR(500)  DEFAULT NULL,
  `create_time` DATETIME      DEFAULT CURRENT_TIMESTAMP,
  `update_time` DATETIME      DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted`     TINYINT       NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  KEY `idx_batch_id` (`batch_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='成本核算';

-- 6.2 收支管理
DROP TABLE IF EXISTS `fin_income_expense`;
CREATE TABLE `fin_income_expense` (
  `id`               BIGINT        NOT NULL AUTO_INCREMENT,
  `type`             VARCHAR(20)   NOT NULL COMMENT '类型: 收入/支出',
  `category`         VARCHAR(50)   DEFAULT NULL COMMENT '分类',
  `amount`           DECIMAL(12,2) DEFAULT NULL,
  `related_order_id` BIGINT        DEFAULT NULL COMMENT '关联订单',
  `record_date`      DATE          DEFAULT NULL,
  `operator_id`      BIGINT        DEFAULT NULL,
  `remark`           VARCHAR(500)  DEFAULT NULL,
  `create_time`      DATETIME      DEFAULT CURRENT_TIMESTAMP,
  `update_time`      DATETIME      DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted`          TINYINT       NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  KEY `idx_related_order_id` (`related_order_id`),
  KEY `idx_operator_id`      (`operator_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='收支管理';

-- 6.3 对账管理
DROP TABLE IF EXISTS `fin_reconciliation`;
CREATE TABLE `fin_reconciliation` (
  `id`           BIGINT        NOT NULL AUTO_INCREMENT,
  `partner_id`   BIGINT        DEFAULT NULL COMMENT '往来单位',
  `partner_type` VARCHAR(20)   DEFAULT NULL COMMENT '单位类型',
  `period`       VARCHAR(20)   DEFAULT NULL COMMENT '期间',
  `receivable`   DECIMAL(12,2) NOT NULL DEFAULT 0 COMMENT '应收',
  `received`     DECIMAL(12,2) NOT NULL DEFAULT 0 COMMENT '已收',
  `payable`      DECIMAL(12,2) NOT NULL DEFAULT 0 COMMENT '应付',
  `paid`         DECIMAL(12,2) NOT NULL DEFAULT 0 COMMENT '已付',
  `balance`      DECIMAL(12,2) NOT NULL DEFAULT 0 COMMENT '余额',
  `status`       VARCHAR(20)   DEFAULT NULL COMMENT '状态',
  `create_time`  DATETIME      DEFAULT CURRENT_TIMESTAMP,
  `update_time`  DATETIME      DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted`      TINYINT       NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  KEY `idx_partner_id` (`partner_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='对账管理';

-- ============================================================
-- 7. 系统模块 (8 tables)
-- ============================================================

-- 7.1 系统用户
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user` (
  `id`          BIGINT       NOT NULL AUTO_INCREMENT,
  `username`    VARCHAR(50)  NOT NULL COMMENT '用户名',
  `password`    VARCHAR(100) NOT NULL COMMENT '密码',
  `nick_name`   VARCHAR(50)  DEFAULT NULL COMMENT '昵称',
  `avatar`      VARCHAR(255) DEFAULT NULL COMMENT '头像',
  `phone`       VARCHAR(20)  DEFAULT NULL,
  `email`       VARCHAR(100) DEFAULT NULL,
  `status`      TINYINT      NOT NULL DEFAULT 1 COMMENT '1-启用 0-停用',
  `create_time` DATETIME     DEFAULT CURRENT_TIMESTAMP,
  `update_time` DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted`     TINYINT      NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统用户';

-- 7.2 角色
DROP TABLE IF EXISTS `sys_role`;
CREATE TABLE `sys_role` (
  `id`          BIGINT      NOT NULL AUTO_INCREMENT,
  `role_name`   VARCHAR(50) NOT NULL COMMENT '角色名称',
  `role_key`    VARCHAR(50) NOT NULL COMMENT '角色标识',
  `status`      TINYINT     NOT NULL DEFAULT 1,
  `remark`      VARCHAR(500) DEFAULT NULL,
  `create_time` DATETIME    DEFAULT CURRENT_TIMESTAMP,
  `update_time` DATETIME    DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted`     TINYINT     NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_role_key` (`role_key`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色';

-- 7.3 用户-角色关联
DROP TABLE IF EXISTS `sys_user_role`;
CREATE TABLE `sys_user_role` (
  `user_id` BIGINT NOT NULL COMMENT '用户ID',
  `role_id` BIGINT NOT NULL COMMENT '角色ID',
  PRIMARY KEY (`user_id`, `role_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户角色关联';

-- 7.4 菜单/权限
DROP TABLE IF EXISTS `sys_menu`;
CREATE TABLE `sys_menu` (
  `id`          BIGINT      NOT NULL AUTO_INCREMENT,
  `parent_id`   BIGINT      NOT NULL DEFAULT 0 COMMENT '父菜单ID',
  `menu_name`   VARCHAR(50) NOT NULL COMMENT '菜单名称',
  `path`        VARCHAR(200) DEFAULT NULL COMMENT '路由路径',
  `component`   VARCHAR(200) DEFAULT NULL COMMENT '组件路径',
  `perms`       VARCHAR(100) DEFAULT NULL COMMENT '权限标识',
  `menu_type`   CHAR(1)      DEFAULT NULL COMMENT 'M-目录 C-菜单 F-按钮',
  `icon`        VARCHAR(100) DEFAULT NULL COMMENT '图标',
  `sort`        INT          NOT NULL DEFAULT 0 COMMENT '排序',
  `visible`     TINYINT      NOT NULL DEFAULT 1 COMMENT '是否可见',
  `create_time` DATETIME     DEFAULT CURRENT_TIMESTAMP,
  `update_time` DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted`     TINYINT      NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  KEY `idx_parent_id` (`parent_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='菜单权限';

-- 7.5 角色-菜单关联
DROP TABLE IF EXISTS `sys_role_menu`;
CREATE TABLE `sys_role_menu` (
  `role_id` BIGINT NOT NULL COMMENT '角色ID',
  `menu_id` BIGINT NOT NULL COMMENT '菜单ID',
  PRIMARY KEY (`role_id`, `menu_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色菜单关联';

-- 7.6 操作日志
DROP TABLE IF EXISTS `sys_operation_log`;
CREATE TABLE `sys_operation_log` (
  `id`           BIGINT       NOT NULL AUTO_INCREMENT,
  `user_id`      BIGINT       DEFAULT NULL,
  `username`     VARCHAR(50)  DEFAULT NULL,
  `module`       VARCHAR(50)  DEFAULT NULL COMMENT '所属模块',
  `operation`    VARCHAR(50)  DEFAULT NULL COMMENT '操作类型',
  `method`       VARCHAR(200) DEFAULT NULL COMMENT '请求方法',
  `params`       TEXT         DEFAULT NULL COMMENT '请求参数',
  `ip`           VARCHAR(50)  DEFAULT NULL COMMENT 'IP地址',
  `result`       VARCHAR(20)  DEFAULT NULL COMMENT '操作结果',
  `operate_time` DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '操作时间',
  PRIMARY KEY (`id`),
  KEY `idx_user_id`      (`user_id`),
  KEY `idx_operate_time` (`operate_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='操作日志';

-- 7.7 系统参数
DROP TABLE IF EXISTS `sys_config`;
CREATE TABLE `sys_config` (
  `id`           BIGINT       NOT NULL AUTO_INCREMENT,
  `config_name`  VARCHAR(100) NOT NULL COMMENT '参数名称',
  `config_key`   VARCHAR(100) NOT NULL COMMENT '参数键',
  `config_value` VARCHAR(500) DEFAULT NULL COMMENT '参数值',
  `remark`       VARCHAR(500) DEFAULT NULL,
  `create_time`  DATETIME     DEFAULT CURRENT_TIMESTAMP,
  `update_time`  DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted`      TINYINT      NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_config_key` (`config_key`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统参数';

-- 7.8 系统通知
DROP TABLE IF EXISTS `sys_notification`;
CREATE TABLE `sys_notification` (
  `id`          BIGINT       NOT NULL AUTO_INCREMENT,
  `title`       VARCHAR(200) DEFAULT NULL COMMENT '标题',
  `content`     TEXT         DEFAULT NULL COMMENT '内容',
  `type`        VARCHAR(50)  DEFAULT NULL COMMENT '通知类型',
  `target_role` VARCHAR(50)  DEFAULT NULL COMMENT '目标角色',
  `is_read`     TINYINT      NOT NULL DEFAULT 0 COMMENT '是否已读',
  `create_time` DATETIME     DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_target_role` (`target_role`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统通知';

-- ============================================================
-- 初始数据
-- ============================================================

-- ---------- 7.2 角色 ----------
INSERT INTO `sys_role` (`id`, `role_name`, `role_key`, `status`, `remark`, `create_time`, `update_time`) VALUES
(1, '超级管理员', 'admin',            1, '系统超级管理员',           NOW(), NOW()),
(2, '养殖员',     'breeder',          1, '负责养殖生产和防疫工作',   NOW(), NOW()),
(3, '仓管员',     'warehouse_keeper', 1, '负责物资仓储管理',         NOW(), NOW()),
(4, '销售员',     'salesperson',      1, '负责销售与采购管理',       NOW(), NOW()),
(5, '财务',       'accountant',       1, '负责财务管理',             NOW(), NOW());

-- ---------- 7.1 管理员账号 (密码: admin123) ----------
INSERT INTO `sys_user` (`id`, `username`, `password`, `nick_name`, `avatar`, `phone`, `email`, `status`, `create_time`, `update_time`) VALUES
(1, 'admin', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '超级管理员', NULL, '13800000000', 'admin@livestock.com', 1, NOW(), NOW());

-- ---------- 7.3 用户-角色 ----------
INSERT INTO `sys_user_role` (`user_id`, `role_id`) VALUES (1, 1);

-- ---------- 7.4 菜单 (一级目录 M) ----------
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `path`, `component`, `perms`, `menu_type`, `icon`, `sort`, `visible`, `create_time`, `update_time`) VALUES
(1, 0, '基础信息管理', '/base',      NULL, NULL, 'M', 'el-icon-s-home',          1, 1, NOW(), NOW()),
(2, 0, '养殖生产管理', '/breeding',  NULL, NULL, 'M', 'el-icon-chicken',         2, 1, NOW(), NOW()),
(3, 0, '疫病防疫管理', '/epidemic',  NULL, NULL, 'M', 'el-icon-first-aid-kit',   3, 1, NOW(), NOW()),
(4, 0, '物资仓储管理', '/warehouse', NULL, NULL, 'M', 'el-icon-box',             4, 1, NOW(), NOW()),
(5, 0, '销售采购管理', '/trade',     NULL, NULL, 'M', 'el-icon-sell',            5, 1, NOW(), NOW()),
(6, 0, '财务管理',     '/finance',   NULL, NULL, 'M', 'el-icon-money',           6, 1, NOW(), NOW()),
(7, 0, '系统管理',     '/system',    NULL, NULL, 'M', 'el-icon-setting',         7, 1, NOW(), NOW());

-- ---------- 二级菜单 (C) ----------
-- 基础信息管理
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `path`, `component`, `perms`, `menu_type`, `icon`, `sort`, `visible`, `create_time`, `update_time`) VALUES
(100, 1, '养殖场管理', 'farm',      'base/farm/index',      'base:farm:list',      'C', 'el-icon-office-building', 1, 1, NOW(), NOW()),
(101, 1, '畜禽档案',   'livestock', 'base/livestock/index', 'base:livestock:list', 'C', 'el-icon-document',        2, 1, NOW(), NOW()),
(102, 1, '人员档案',   'employee',  'base/employee/index',  'base:employee:list',  'C', 'el-icon-user',            3, 1, NOW(), NOW()),
(103, 1, '供应商/客户', 'partner',  'base/partner/index',   'base:partner:list',   'C', 'el-icon-s-custom',        4, 1, NOW(), NOW()),
(104, 1, '数据字典',   'dict',      'base/dict/index',      'base:dict:list',      'C', 'el-icon-notebook-2',      5, 1, NOW(), NOW());

-- 养殖生产管理
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `path`, `component`, `perms`, `menu_type`, `icon`, `sort`, `visible`, `create_time`, `update_time`) VALUES
(200, 2, '批次管理',     'batch',       'breeding/batch/index',       'breeding:batch:list',       'C', 'el-icon-s-order',    1, 1, NOW(), NOW()),
(201, 2, '饲喂管理',     'feed',        'breeding/feed/index',        'breeding:feed:list',        'C', 'el-icon-food',       2, 1, NOW(), NOW()),
(202, 2, '生长发育',     'growth',      'breeding/growth/index',      'breeding:growth:list',      'C', 'el-icon-data-line',  3, 1, NOW(), NOW()),
(203, 2, '存栏管理',     'stock',       'breeding/stock/index',       'breeding:stock:list',       'C', 'el-icon-s-data',     4, 1, NOW(), NOW()),
(204, 2, '出栏管理',     'outgoing',    'breeding/outgoing/index',    'breeding:outgoing:list',    'C', 'el-icon-truck',      5, 1, NOW(), NOW()),
(205, 2, '淘汰/无害化',  'elimination', 'breeding/elimination/index', 'breeding:elimination:list', 'C', 'el-icon-delete',     6, 1, NOW(), NOW());

-- 疫病防疫管理
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `path`, `component`, `perms`, `menu_type`, `icon`, `sort`, `visible`, `create_time`, `update_time`) VALUES
(300, 3, '免疫计划',   'immunePlan', 'epidemic/immunePlan/index', 'epidemic:immunePlan:list', 'C', 'el-icon-date',           1, 1, NOW(), NOW()),
(301, 3, '免疫记录',   'immune',     'epidemic/immune/index',     'epidemic:immune:list',     'C', 'el-icon-first-aid-kit',  2, 1, NOW(), NOW()),
(302, 3, '消毒/驱虫',  'disinfect',  'epidemic/disinfect/index',  'epidemic:disinfect:list',  'C', 'el-icon-s-opportunity',  3, 1, NOW(), NOW()),
(303, 3, '疾病诊疗',   'disease',    'epidemic/disease/index',    'epidemic:disease:list',    'C', 'el-icon-warning',        4, 1, NOW(), NOW()),
(304, 3, '抗体检测',   'antibody',   'epidemic/antibody/index',   'epidemic:antibody:list',   'C', 'el-icon-discover',       5, 1, NOW(), NOW()),
(305, 3, '疫情上报',   'report',     'epidemic/report/index',     'epidemic:report:list',     'C', 'el-icon-bell',           6, 1, NOW(), NOW());

-- 物资仓储管理
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `path`, `component`, `perms`, `menu_type`, `icon`, `sort`, `visible`, `create_time`, `update_time`) VALUES
(400, 4, '物资档案',   'material',    'warehouse/material/index',    'warehouse:material:list',    'C', 'el-icon-goods',            1, 1, NOW(), NOW()),
(401, 4, '采购入库',   'purchase',    'warehouse/purchase/index',    'warehouse:purchase:list',    'C', 'el-icon-shopping-cart-2',  2, 1, NOW(), NOW()),
(402, 4, '领用出库',   'requisition', 'warehouse/requisition/index', 'warehouse:requisition:list', 'C', 'el-icon-s-promotion',      3, 1, NOW(), NOW()),
(403, 4, '库存台账',   'stock',       'warehouse/stock/index',       'warehouse:stock:list',       'C', 'el-icon-s-grid',           4, 1, NOW(), NOW()),
(404, 4, '盘点管理',   'inventory',   'warehouse/inventory/index',   'warehouse:inventory:list',   'C', 'el-icon-s-check',          5, 1, NOW(), NOW());

-- 销售采购管理
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `path`, `component`, `perms`, `menu_type`, `icon`, `sort`, `visible`, `create_time`, `update_time`) VALUES
(500, 5, '销售管理',   'sale',       'trade/sale/index',       'trade:sale:list',       'C', 'el-icon-sell',           1, 1, NOW(), NOW()),
(501, 5, '采购管理',   'purchase',   'trade/purchase/index',   'trade:purchase:list',   'C', 'el-icon-shopping-bag-1', 2, 1, NOW(), NOW()),
(502, 5, '结算管理',   'settlement', 'trade/settlement/index', 'trade:settlement:list', 'C', 'el-icon-wallet',         3, 1, NOW(), NOW());

-- 财务管理
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `path`, `component`, `perms`, `menu_type`, `icon`, `sort`, `visible`, `create_time`, `update_time`) VALUES
(600, 6, '成本核算',   'cost',           'finance/cost/index',           'finance:cost:list',           'C', 'el-icon-coin',              1, 1, NOW(), NOW()),
(601, 6, '收支管理',   'incomeExpense',  'finance/incomeExpense/index',  'finance:incomeExpense:list',  'C', 'el-icon-wallet',            2, 1, NOW(), NOW()),
(602, 6, '财务报表',   'report',         'finance/report/index',         'finance:report:list',         'C', 'el-icon-s-marketing',       3, 1, NOW(), NOW()),
(603, 6, '对账管理',   'reconciliation', 'finance/reconciliation/index', 'finance:reconciliation:list', 'C', 'el-icon-document-checked',  4, 1, NOW(), NOW());

-- 系统管理
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `path`, `component`, `perms`, `menu_type`, `icon`, `sort`, `visible`, `create_time`, `update_time`) VALUES
(700, 7, '用户管理',   'user',   'system/user/index',   'system:user:list',   'C', 'el-icon-user-solid', 1, 1, NOW(), NOW()),
(701, 7, '角色管理',   'role',   'system/role/index',   'system:role:list',   'C', 'el-icon-s-custom',   2, 1, NOW(), NOW()),
(702, 7, '菜单管理',   'menu',   'system/menu/index',   'system:menu:list',   'C', 'el-icon-menu',       3, 1, NOW(), NOW()),
(703, 7, '操作日志',   'log',    'system/log/index',    'system:log:list',    'C', 'el-icon-document',   4, 1, NOW(), NOW()),
(704, 7, '系统参数',   'config', 'system/config/index', 'system:config:list', 'C', 'el-icon-s-tools',    5, 1, NOW(), NOW());

-- ---------- 三级按钮 (F) ----------
-- 养殖场管理 (parent 100)
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `path`, `component`, `perms`, `menu_type`, `icon`, `sort`, `visible`, `create_time`, `update_time`) VALUES
(1001, 100, '新增养殖场', NULL, NULL, 'base:farm:add',    'F', NULL, 1, 1, NOW(), NOW()),
(1002, 100, '编辑养殖场', NULL, NULL, 'base:farm:edit',   'F', NULL, 2, 1, NOW(), NOW()),
(1003, 100, '删除养殖场', NULL, NULL, 'base:farm:delete', 'F', NULL, 3, 1, NOW(), NOW());

-- 畜禽档案 (parent 101)
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `path`, `component`, `perms`, `menu_type`, `icon`, `sort`, `visible`, `create_time`, `update_time`) VALUES
(1011, 101, '新增畜禽', NULL, NULL, 'base:livestock:add',    'F', NULL, 1, 1, NOW(), NOW()),
(1012, 101, '编辑畜禽', NULL, NULL, 'base:livestock:edit',   'F', NULL, 2, 1, NOW(), NOW()),
(1013, 101, '删除畜禽', NULL, NULL, 'base:livestock:delete', 'F', NULL, 3, 1, NOW(), NOW());

-- 人员档案 (parent 102)
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `path`, `component`, `perms`, `menu_type`, `icon`, `sort`, `visible`, `create_time`, `update_time`) VALUES
(1021, 102, '新增人员', NULL, NULL, 'base:employee:add',    'F', NULL, 1, 1, NOW(), NOW()),
(1022, 102, '编辑人员', NULL, NULL, 'base:employee:edit',   'F', NULL, 2, 1, NOW(), NOW()),
(1023, 102, '删除人员', NULL, NULL, 'base:employee:delete', 'F', NULL, 3, 1, NOW(), NOW());

-- 供应商/客户 (parent 103)
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `path`, `component`, `perms`, `menu_type`, `icon`, `sort`, `visible`, `create_time`, `update_time`) VALUES
(1031, 103, '新增合作伙伴', NULL, NULL, 'base:partner:add',    'F', NULL, 1, 1, NOW(), NOW()),
(1032, 103, '编辑合作伙伴', NULL, NULL, 'base:partner:edit',   'F', NULL, 2, 1, NOW(), NOW()),
(1033, 103, '删除合作伙伴', NULL, NULL, 'base:partner:delete', 'F', NULL, 3, 1, NOW(), NOW());

-- 数据字典 (parent 104)
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `path`, `component`, `perms`, `menu_type`, `icon`, `sort`, `visible`, `create_time`, `update_time`) VALUES
(1041, 104, '新增字典', NULL, NULL, 'base:dict:add',    'F', NULL, 1, 1, NOW(), NOW()),
(1042, 104, '编辑字典', NULL, NULL, 'base:dict:edit',   'F', NULL, 2, 1, NOW(), NOW()),
(1043, 104, '删除字典', NULL, NULL, 'base:dict:delete', 'F', NULL, 3, 1, NOW(), NOW());

-- 批次管理 (parent 200)
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `path`, `component`, `perms`, `menu_type`, `icon`, `sort`, `visible`, `create_time`, `update_time`) VALUES
(2001, 200, '新增批次', NULL, NULL, 'breeding:batch:add',    'F', NULL, 1, 1, NOW(), NOW()),
(2002, 200, '编辑批次', NULL, NULL, 'breeding:batch:edit',   'F', NULL, 2, 1, NOW(), NOW()),
(2003, 200, '删除批次', NULL, NULL, 'breeding:batch:delete', 'F', NULL, 3, 1, NOW(), NOW());

-- 饲喂管理 (parent 201)
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `path`, `component`, `perms`, `menu_type`, `icon`, `sort`, `visible`, `create_time`, `update_time`) VALUES
(2011, 201, '新增饲喂', NULL, NULL, 'breeding:feed:add',    'F', NULL, 1, 1, NOW(), NOW()),
(2012, 201, '编辑饲喂', NULL, NULL, 'breeding:feed:edit',   'F', NULL, 2, 1, NOW(), NOW()),
(2013, 201, '删除饲喂', NULL, NULL, 'breeding:feed:delete', 'F', NULL, 3, 1, NOW(), NOW());

-- 生长发育 (parent 202)
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `path`, `component`, `perms`, `menu_type`, `icon`, `sort`, `visible`, `create_time`, `update_time`) VALUES
(2021, 202, '新增记录', NULL, NULL, 'breeding:growth:add',    'F', NULL, 1, 1, NOW(), NOW()),
(2022, 202, '编辑记录', NULL, NULL, 'breeding:growth:edit',   'F', NULL, 2, 1, NOW(), NOW()),
(2023, 202, '删除记录', NULL, NULL, 'breeding:growth:delete', 'F', NULL, 3, 1, NOW(), NOW());

-- 存栏管理 (parent 203)
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `path`, `component`, `perms`, `menu_type`, `icon`, `sort`, `visible`, `create_time`, `update_time`) VALUES
(2031, 203, '新增存栏', NULL, NULL, 'breeding:stock:add',    'F', NULL, 1, 1, NOW(), NOW()),
(2032, 203, '编辑存栏', NULL, NULL, 'breeding:stock:edit',   'F', NULL, 2, 1, NOW(), NOW()),
(2033, 203, '删除存栏', NULL, NULL, 'breeding:stock:delete', 'F', NULL, 3, 1, NOW(), NOW());

-- 出栏管理 (parent 204)
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `path`, `component`, `perms`, `menu_type`, `icon`, `sort`, `visible`, `create_time`, `update_time`) VALUES
(2041, 204, '新增出栏', NULL, NULL, 'breeding:outgoing:add',    'F', NULL, 1, 1, NOW(), NOW()),
(2042, 204, '编辑出栏', NULL, NULL, 'breeding:outgoing:edit',   'F', NULL, 2, 1, NOW(), NOW()),
(2043, 204, '删除出栏', NULL, NULL, 'breeding:outgoing:delete', 'F', NULL, 3, 1, NOW(), NOW());

-- 淘汰/无害化 (parent 205)
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `path`, `component`, `perms`, `menu_type`, `icon`, `sort`, `visible`, `create_time`, `update_time`) VALUES
(2051, 205, '新增淘汰', NULL, NULL, 'breeding:elimination:add',    'F', NULL, 1, 1, NOW(), NOW()),
(2052, 205, '编辑淘汰', NULL, NULL, 'breeding:elimination:edit',   'F', NULL, 2, 1, NOW(), NOW()),
(2053, 205, '删除淘汰', NULL, NULL, 'breeding:elimination:delete', 'F', NULL, 3, 1, NOW(), NOW());

-- 免疫计划 (parent 300)
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `path`, `component`, `perms`, `menu_type`, `icon`, `sort`, `visible`, `create_time`, `update_time`) VALUES
(3001, 300, '新增免疫计划', NULL, NULL, 'epidemic:immunePlan:add',    'F', NULL, 1, 1, NOW(), NOW()),
(3002, 300, '编辑免疫计划', NULL, NULL, 'epidemic:immunePlan:edit',   'F', NULL, 2, 1, NOW(), NOW()),
(3003, 300, '删除免疫计划', NULL, NULL, 'epidemic:immunePlan:delete', 'F', NULL, 3, 1, NOW(), NOW());

-- 免疫记录 (parent 301)
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `path`, `component`, `perms`, `menu_type`, `icon`, `sort`, `visible`, `create_time`, `update_time`) VALUES
(3011, 301, '新增免疫记录', NULL, NULL, 'epidemic:immune:add',    'F', NULL, 1, 1, NOW(), NOW()),
(3012, 301, '编辑免疫记录', NULL, NULL, 'epidemic:immune:edit',   'F', NULL, 2, 1, NOW(), NOW()),
(3013, 301, '删除免疫记录', NULL, NULL, 'epidemic:immune:delete', 'F', NULL, 3, 1, NOW(), NOW());

-- 消毒/驱虫 (parent 302)
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `path`, `component`, `perms`, `menu_type`, `icon`, `sort`, `visible`, `create_time`, `update_time`) VALUES
(3021, 302, '新增消毒记录', NULL, NULL, 'epidemic:disinfect:add',    'F', NULL, 1, 1, NOW(), NOW()),
(3022, 302, '编辑消毒记录', NULL, NULL, 'epidemic:disinfect:edit',   'F', NULL, 2, 1, NOW(), NOW()),
(3023, 302, '删除消毒记录', NULL, NULL, 'epidemic:disinfect:delete', 'F', NULL, 3, 1, NOW(), NOW());

-- 疾病诊疗 (parent 303)
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `path`, `component`, `perms`, `menu_type`, `icon`, `sort`, `visible`, `create_time`, `update_time`) VALUES
(3031, 303, '新增诊疗', NULL, NULL, 'epidemic:disease:add',    'F', NULL, 1, 1, NOW(), NOW()),
(3032, 303, '编辑诊疗', NULL, NULL, 'epidemic:disease:edit',   'F', NULL, 2, 1, NOW(), NOW()),
(3033, 303, '删除诊疗', NULL, NULL, 'epidemic:disease:delete', 'F', NULL, 3, 1, NOW(), NOW());

-- 抗体检测 (parent 304)
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `path`, `component`, `perms`, `menu_type`, `icon`, `sort`, `visible`, `create_time`, `update_time`) VALUES
(3041, 304, '新增检测', NULL, NULL, 'epidemic:antibody:add',    'F', NULL, 1, 1, NOW(), NOW()),
(3042, 304, '编辑检测', NULL, NULL, 'epidemic:antibody:edit',   'F', NULL, 2, 1, NOW(), NOW()),
(3043, 304, '删除检测', NULL, NULL, 'epidemic:antibody:delete', 'F', NULL, 3, 1, NOW(), NOW());

-- 疫情上报 (parent 305)
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `path`, `component`, `perms`, `menu_type`, `icon`, `sort`, `visible`, `create_time`, `update_time`) VALUES
(3051, 305, '新增疫情上报', NULL, NULL, 'epidemic:report:add',    'F', NULL, 1, 1, NOW(), NOW()),
(3052, 305, '编辑疫情上报', NULL, NULL, 'epidemic:report:edit',   'F', NULL, 2, 1, NOW(), NOW()),
(3053, 305, '删除疫情上报', NULL, NULL, 'epidemic:report:delete', 'F', NULL, 3, 1, NOW(), NOW());

-- 物资档案 (parent 400)
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `path`, `component`, `perms`, `menu_type`, `icon`, `sort`, `visible`, `create_time`, `update_time`) VALUES
(4001, 400, '新增物资', NULL, NULL, 'warehouse:material:add',    'F', NULL, 1, 1, NOW(), NOW()),
(4002, 400, '编辑物资', NULL, NULL, 'warehouse:material:edit',   'F', NULL, 2, 1, NOW(), NOW()),
(4003, 400, '删除物资', NULL, NULL, 'warehouse:material:delete', 'F', NULL, 3, 1, NOW(), NOW());

-- 采购入库 (parent 401)
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `path`, `component`, `perms`, `menu_type`, `icon`, `sort`, `visible`, `create_time`, `update_time`) VALUES
(4011, 401, '新增采购入库', NULL, NULL, 'warehouse:purchase:add',    'F', NULL, 1, 1, NOW(), NOW()),
(4012, 401, '编辑采购入库', NULL, NULL, 'warehouse:purchase:edit',   'F', NULL, 2, 1, NOW(), NOW()),
(4013, 401, '删除采购入库', NULL, NULL, 'warehouse:purchase:delete', 'F', NULL, 3, 1, NOW(), NOW());

-- 领用出库 (parent 402)
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `path`, `component`, `perms`, `menu_type`, `icon`, `sort`, `visible`, `create_time`, `update_time`) VALUES
(4021, 402, '新增领用', NULL, NULL, 'warehouse:requisition:add',    'F', NULL, 1, 1, NOW(), NOW()),
(4022, 402, '编辑领用', NULL, NULL, 'warehouse:requisition:edit',   'F', NULL, 2, 1, NOW(), NOW()),
(4023, 402, '删除领用', NULL, NULL, 'warehouse:requisition:delete', 'F', NULL, 3, 1, NOW(), NOW());

-- 库存台账 (parent 403)
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `path`, `component`, `perms`, `menu_type`, `icon`, `sort`, `visible`, `create_time`, `update_time`) VALUES
(4031, 403, '新增库存', NULL, NULL, 'warehouse:stock:add',    'F', NULL, 1, 1, NOW(), NOW()),
(4032, 403, '编辑库存', NULL, NULL, 'warehouse:stock:edit',   'F', NULL, 2, 1, NOW(), NOW()),
(4033, 403, '删除库存', NULL, NULL, 'warehouse:stock:delete', 'F', NULL, 3, 1, NOW(), NOW());

-- 盘点管理 (parent 404)
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `path`, `component`, `perms`, `menu_type`, `icon`, `sort`, `visible`, `create_time`, `update_time`) VALUES
(4041, 404, '新增盘点', NULL, NULL, 'warehouse:inventory:add',    'F', NULL, 1, 1, NOW(), NOW()),
(4042, 404, '编辑盘点', NULL, NULL, 'warehouse:inventory:edit',   'F', NULL, 2, 1, NOW(), NOW()),
(4043, 404, '删除盘点', NULL, NULL, 'warehouse:inventory:delete', 'F', NULL, 3, 1, NOW(), NOW());

-- 销售管理 (parent 500)
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `path`, `component`, `perms`, `menu_type`, `icon`, `sort`, `visible`, `create_time`, `update_time`) VALUES
(5001, 500, '新增销售单', NULL, NULL, 'trade:sale:add',    'F', NULL, 1, 1, NOW(), NOW()),
(5002, 500, '编辑销售单', NULL, NULL, 'trade:sale:edit',   'F', NULL, 2, 1, NOW(), NOW()),
(5003, 500, '删除销售单', NULL, NULL, 'trade:sale:delete', 'F', NULL, 3, 1, NOW(), NOW());

-- 采购管理 (parent 501)
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `path`, `component`, `perms`, `menu_type`, `icon`, `sort`, `visible`, `create_time`, `update_time`) VALUES
(5011, 501, '新增采购单', NULL, NULL, 'trade:purchase:add',    'F', NULL, 1, 1, NOW(), NOW()),
(5012, 501, '编辑采购单', NULL, NULL, 'trade:purchase:edit',   'F', NULL, 2, 1, NOW(), NOW()),
(5013, 501, '删除采购单', NULL, NULL, 'trade:purchase:delete', 'F', NULL, 3, 1, NOW(), NOW());

-- 结算管理 (parent 502)
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `path`, `component`, `perms`, `menu_type`, `icon`, `sort`, `visible`, `create_time`, `update_time`) VALUES
(5021, 502, '新增结算', NULL, NULL, 'trade:settlement:add',    'F', NULL, 1, 1, NOW(), NOW()),
(5022, 502, '编辑结算', NULL, NULL, 'trade:settlement:edit',   'F', NULL, 2, 1, NOW(), NOW()),
(5023, 502, '删除结算', NULL, NULL, 'trade:settlement:delete', 'F', NULL, 3, 1, NOW(), NOW());

-- 成本核算 (parent 600)
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `path`, `component`, `perms`, `menu_type`, `icon`, `sort`, `visible`, `create_time`, `update_time`) VALUES
(6001, 600, '新增成本', NULL, NULL, 'finance:cost:add',    'F', NULL, 1, 1, NOW(), NOW()),
(6002, 600, '编辑成本', NULL, NULL, 'finance:cost:edit',   'F', NULL, 2, 1, NOW(), NOW()),
(6003, 600, '删除成本', NULL, NULL, 'finance:cost:delete', 'F', NULL, 3, 1, NOW(), NOW());

-- 收支管理 (parent 601)
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `path`, `component`, `perms`, `menu_type`, `icon`, `sort`, `visible`, `create_time`, `update_time`) VALUES
(6011, 601, '新增收支', NULL, NULL, 'finance:incomeExpense:add',    'F', NULL, 1, 1, NOW(), NOW()),
(6012, 601, '编辑收支', NULL, NULL, 'finance:incomeExpense:edit',   'F', NULL, 2, 1, NOW(), NOW()),
(6013, 601, '删除收支', NULL, NULL, 'finance:incomeExpense:delete', 'F', NULL, 3, 1, NOW(), NOW());

-- 对账管理 (parent 603)
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `path`, `component`, `perms`, `menu_type`, `icon`, `sort`, `visible`, `create_time`, `update_time`) VALUES
(6031, 603, '新增对账', NULL, NULL, 'finance:reconciliation:add',    'F', NULL, 1, 1, NOW(), NOW()),
(6032, 603, '编辑对账', NULL, NULL, 'finance:reconciliation:edit',   'F', NULL, 2, 1, NOW(), NOW()),
(6033, 603, '删除对账', NULL, NULL, 'finance:reconciliation:delete', 'F', NULL, 3, 1, NOW(), NOW());

-- 用户管理 (parent 700)
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `path`, `component`, `perms`, `menu_type`, `icon`, `sort`, `visible`, `create_time`, `update_time`) VALUES
(7001, 700, '新增用户', NULL, NULL, 'system:user:add',    'F', NULL, 1, 1, NOW(), NOW()),
(7002, 700, '编辑用户', NULL, NULL, 'system:user:edit',   'F', NULL, 2, 1, NOW(), NOW()),
(7003, 700, '删除用户', NULL, NULL, 'system:user:delete', 'F', NULL, 3, 1, NOW(), NOW()),
(7004, 700, '重置密码', NULL, NULL, 'system:user:resetPwd', 'F', NULL, 4, 1, NOW(), NOW());

-- 角色管理 (parent 701)
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `path`, `component`, `perms`, `menu_type`, `icon`, `sort`, `visible`, `create_time`, `update_time`) VALUES
(7011, 701, '新增角色', NULL, NULL, 'system:role:add',    'F', NULL, 1, 1, NOW(), NOW()),
(7012, 701, '编辑角色', NULL, NULL, 'system:role:edit',   'F', NULL, 2, 1, NOW(), NOW()),
(7013, 701, '删除角色', NULL, NULL, 'system:role:delete', 'F', NULL, 3, 1, NOW(), NOW());

-- 菜单管理 (parent 702)
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `path`, `component`, `perms`, `menu_type`, `icon`, `sort`, `visible`, `create_time`, `update_time`) VALUES
(7021, 702, '新增菜单', NULL, NULL, 'system:menu:add',    'F', NULL, 1, 1, NOW(), NOW()),
(7022, 702, '编辑菜单', NULL, NULL, 'system:menu:edit',   'F', NULL, 2, 1, NOW(), NOW()),
(7023, 702, '删除菜单', NULL, NULL, 'system:menu:delete', 'F', NULL, 3, 1, NOW(), NOW());

-- 系统参数 (parent 704)
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `path`, `component`, `perms`, `menu_type`, `icon`, `sort`, `visible`, `create_time`, `update_time`) VALUES
(7041, 704, '新增参数', NULL, NULL, 'system:config:add',    'F', NULL, 1, 1, NOW(), NOW()),
(7042, 704, '编辑参数', NULL, NULL, 'system:config:edit',   'F', NULL, 2, 1, NOW(), NOW()),
(7043, 704, '删除参数', NULL, NULL, 'system:config:delete', 'F', NULL, 3, 1, NOW(), NOW());

-- ---------- 7.5 角色-菜单 ----------

-- admin (role_id=1): 拥有所有菜单
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`)
SELECT 1, `id` FROM `sys_menu`;

-- breeder (role_id=2): 基础-畜禽, 养殖全部, 防疫全部, 仓储-领用
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES
-- 基础 > 畜禽档案
(2, 1), (2, 101), (2, 1011), (2, 1012), (2, 1013),
-- 养殖生产
(2, 2),
(2, 200), (2, 2001), (2, 2002), (2, 2003),
(2, 201), (2, 2011), (2, 2012), (2, 2013),
(2, 202), (2, 2021), (2, 2022), (2, 2023),
(2, 203), (2, 2031), (2, 2032), (2, 2033),
(2, 204), (2, 2041), (2, 2042), (2, 2043),
(2, 205), (2, 2051), (2, 2052), (2, 2053),
-- 防疫
(2, 3),
(2, 300), (2, 3001), (2, 3002), (2, 3003),
(2, 301), (2, 3011), (2, 3012), (2, 3013),
(2, 302), (2, 3021), (2, 3022), (2, 3023),
(2, 303), (2, 3031), (2, 3032), (2, 3033),
(2, 304), (2, 3041), (2, 3042), (2, 3043),
(2, 305), (2, 3051), (2, 3052), (2, 3053),
-- 仓储 > 领用出库
(2, 4), (2, 402), (2, 4021), (2, 4022), (2, 4023);

-- warehouse_keeper (role_id=3): 仓储全部
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES
(3, 4),
(3, 400), (3, 4001), (3, 4002), (3, 4003),
(3, 401), (3, 4011), (3, 4012), (3, 4013),
(3, 402), (3, 4021), (3, 4022), (3, 4023),
(3, 403), (3, 4031), (3, 4032), (3, 4033),
(3, 404), (3, 4041), (3, 4042), (3, 4043);

-- salesperson (role_id=4): 基础-供应商, 出栏(只读), 销售采购全部
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES
-- 基础 > 供应商/客户
(4, 1), (4, 103), (4, 1031), (4, 1032), (4, 1033),
-- 养殖 > 出栏(只读)
(4, 2), (4, 204),
-- 销售采购
(4, 5),
(4, 500), (4, 5001), (4, 5002), (4, 5003),
(4, 501), (4, 5011), (4, 5012), (4, 5013),
(4, 502), (4, 5021), (4, 5022), (4, 5023);

-- accountant (role_id=5): 销售采购(只读), 财务全部
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES
-- 销售采购(只读)
(5, 5), (5, 500), (5, 501), (5, 502),
-- 财务
(5, 6),
(5, 600), (5, 6001), (5, 6002), (5, 6003),
(5, 601), (5, 6011), (5, 6012), (5, 6013),
(5, 602),
(5, 603), (5, 6031), (5, 6032), (5, 6033);

-- ---------- 7.7 系统参数 ----------
INSERT INTO `sys_config` (`config_name`, `config_key`, `config_value`, `remark`, `create_time`, `update_time`) VALUES
('料肉比标准值',     'breed.standard.fcr',               '2.8',  '标准料肉比',                     NOW(), NOW()),
('存栏预警上限',     'breed.stock.max.warning',          '1000', '存栏量超过此值预警',             NOW(), NOW()),
('保质期预警天数',   'warehouse.expiry.warning.days',    '30',   '物资保质期到期前预警天数',       NOW(), NOW()),
('库存下限预警',     'warehouse.stock.min.warning',      '100',  '库存低于此值预警',               NOW(), NOW()),
('免疫到期提醒天数', 'epidemic.immune.reminder.days',     '7',    '免疫到期前提醒天数',             NOW(), NOW());

-- ---------- 1.5 数据字典类型 ----------
INSERT INTO `base_dict_type` (`id`, `dict_name`, `dict_code`, `status`, `create_time`, `update_time`) VALUES
(1, '养殖品类', 'breed_category',    1, NOW(), NOW()),
(2, '畜禽阶段', 'livestock_stage',   1, NOW(), NOW()),
(3, '防疫类型', 'epidemic_type',     1, NOW(), NOW()),
(4, '饲料类型', 'feed_type',         1, NOW(), NOW()),
(5, '物资分类', 'material_category', 1, NOW(), NOW()),
(6, '结算方式', 'settlement_type',   1, NOW(), NOW());

-- ---------- 1.6 数据字典值 ----------
-- 养殖品类
INSERT INTO `base_dict_data` (`dict_type_id`, `label`, `value`, `sort`, `status`, `create_time`, `update_time`) VALUES
(1, '猪', 'pig',     1, 1, NOW(), NOW()),
(1, '牛', 'cattle',  2, 1, NOW(), NOW()),
(1, '羊', 'sheep',   3, 1, NOW(), NOW()),
(1, '禽', 'poultry', 4, 1, NOW(), NOW());

-- 畜禽阶段
INSERT INTO `base_dict_data` (`dict_type_id`, `label`, `value`, `sort`, `status`, `create_time`, `update_time`) VALUES
(2, '哺乳', 'suckling',  1, 1, NOW(), NOW()),
(2, '保育', 'nursery',   2, 1, NOW(), NOW()),
(2, '育肥', 'fattening', 3, 1, NOW(), NOW()),
(2, '后备', 'reserve',   4, 1, NOW(), NOW()),
(2, '妊娠', 'gestation', 5, 1, NOW(), NOW());

-- 防疫类型
INSERT INTO `base_dict_data` (`dict_type_id`, `label`, `value`, `sort`, `status`, `create_time`, `update_time`) VALUES
(3, '免疫', 'immune',     1, 1, NOW(), NOW()),
(3, '驱虫', 'deworm',     2, 1, NOW(), NOW()),
(3, '消毒', 'disinfect',  3, 1, NOW(), NOW());

-- 饲料类型
INSERT INTO `base_dict_data` (`dict_type_id`, `label`, `value`, `sort`, `status`, `create_time`, `update_time`) VALUES
(4, '主料',   'main',     1, 1, NOW(), NOW()),
(4, '辅料',   'auxiliary', 2, 1, NOW(), NOW()),
(4, '添加剂', 'additive', 3, 1, NOW(), NOW());

-- 物资分类
INSERT INTO `base_dict_data` (`dict_type_id`, `label`, `value`, `sort`, `status`, `create_time`, `update_time`) VALUES
(5, '饲料类',     'feed',      1, 1, NOW(), NOW()),
(5, '兽药类',     'medicine',  2, 1, NOW(), NOW()),
(5, '养殖设备类', 'equipment', 3, 1, NOW(), NOW()),
(5, '易耗品类',   'consumable', 4, 1, NOW(), NOW());

-- 结算方式
INSERT INTO `base_dict_data` (`dict_type_id`, `label`, `value`, `sort`, `status`, `create_time`, `update_time`) VALUES
(6, '现款',     'cash',     1, 1, NOW(), NOW()),
(6, '赊销',     'credit',   2, 1, NOW(), NOW()),
(6, '银行转账', 'transfer', 3, 1, NOW(), NOW());

SET FOREIGN_KEY_CHECKS = 1;
