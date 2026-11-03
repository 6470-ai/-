-- =====================================================================
-- 充电桩预约与计费系统 V2 升级脚本
-- 功能增强：订单/计费明细增加「服务费」字段
-- 说明：在已创建 V1 库的 MySQL 上执行本脚本；全新安装请直接使用 charging_pile_db.sql
-- =====================================================================
USE charging_pile_db;

-- 订单表增加服务费
ALTER TABLE t_order
    ADD COLUMN service_fee DECIMAL(6,2) DEFAULT 0.00 COMMENT '服务费(元)' AFTER unit_price;

-- 计费表增加服务费
ALTER TABLE t_billing
    ADD COLUMN service_fee DECIMAL(6,2) DEFAULT 0.00 COMMENT '服务费(元)' AFTER unit_price;

-- 更新已有示例数据：补齐服务费（电费 + 2 元服务费）
UPDATE t_order SET service_fee = 2.00 WHERE id = 1;
UPDATE t_order SET amount = ROUND(energy * unit_price + service_fee, 2) WHERE id = 1;
UPDATE t_billing SET service_fee = 2.00 WHERE id = 1;
UPDATE t_billing SET amount = ROUND(energy * unit_price + service_fee, 2) WHERE id = 1;
