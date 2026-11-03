-- =====================================================================
-- 充电桩预约与计费系统 数据库脚本
-- 说明：在 MySQL 中直接执行本文件即可完成建库、建表、初始化数据
-- 默认数据库密码为 root，如不同请同步修改 src/main/resources/jdbc.properties
-- =====================================================================

DROP DATABASE IF EXISTS charging_pile_db;
CREATE DATABASE charging_pile_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE charging_pile_db;

-- ---------------------------------------------------------------------
-- 1. 用户表（简化，演示用）
-- ---------------------------------------------------------------------
DROP TABLE IF EXISTS t_user;
CREATE TABLE t_user (
    id          INT          NOT NULL AUTO_INCREMENT COMMENT '用户ID',
    username    VARCHAR(50)  NOT NULL COMMENT '用户名',
    password    VARCHAR(50)  NOT NULL COMMENT '密码',
    phone       VARCHAR(20)  DEFAULT NULL COMMENT '手机号',
    balance     DECIMAL(10,2) DEFAULT 0.00 COMMENT '账户余额(元)',
    create_time DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_username (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- ---------------------------------------------------------------------
-- 2. 桩位表：status 0空闲 1占用 2故障；unit_price 为每度电价(元/度)
-- ---------------------------------------------------------------------
DROP TABLE IF EXISTS t_pile;
CREATE TABLE t_pile (
    id          INT          NOT NULL AUTO_INCREMENT COMMENT '桩位ID',
    pile_name   VARCHAR(50)  NOT NULL COMMENT '桩位名称',
    location    VARCHAR(100) DEFAULT NULL COMMENT '安装位置',
    pile_type   VARCHAR(10)  DEFAULT '慢充' COMMENT '类型：慢充/快充',
    power       DECIMAL(5,1) DEFAULT 7.0 COMMENT '功率(kW)',
    unit_price  DECIMAL(6,2) DEFAULT 1.00 COMMENT '单价(元/度)',
    status      TINYINT      DEFAULT 0 COMMENT '0空闲 1占用 2故障',
    create_time DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='充电桩位表';

-- ---------------------------------------------------------------------
-- 3. 预约表：status 0待使用 1已使用 2已取消 3已过期
-- ---------------------------------------------------------------------
DROP TABLE IF EXISTS t_reservation;
CREATE TABLE t_reservation (
    id          INT      NOT NULL AUTO_INCREMENT COMMENT '预约ID',
    user_id     INT      NOT NULL COMMENT '用户ID',
    pile_id     INT      NOT NULL COMMENT '桩位ID',
    start_time  DATETIME DEFAULT NULL COMMENT '预约开始时间',
    end_time    DATETIME DEFAULT NULL COMMENT '预约结束时间',
    status      TINYINT  DEFAULT 0 COMMENT '0待使用 1已使用 2已取消 3已过期',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (id),
    KEY idx_user (user_id),
    KEY idx_pile (pile_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='预约表';

-- ---------------------------------------------------------------------
-- 4. 订单表：status 0待支付 1已支付 2已完成 3已取消
--    订单由一次完成的充电产生，金额 = 电费(充电量×单价) + 服务费
-- ---------------------------------------------------------------------
DROP TABLE IF EXISTS t_order;
CREATE TABLE t_order (
    id             INT          NOT NULL AUTO_INCREMENT COMMENT '订单ID',
    order_no       VARCHAR(32)  NOT NULL COMMENT '订单编号',
    user_id        INT          NOT NULL COMMENT '用户ID',
    pile_id        INT          NOT NULL COMMENT '桩位ID',
    reservation_id INT          DEFAULT NULL COMMENT '关联预约ID',
    start_time     DATETIME     DEFAULT NULL COMMENT '充电开始时间',
    end_time       DATETIME     DEFAULT NULL COMMENT '充电结束时间',
    energy         DECIMAL(6,2) DEFAULT 0.00 COMMENT '充电量(度)',
    unit_price     DECIMAL(6,2) DEFAULT 0.00 COMMENT '单价(元/度)',
    service_fee    DECIMAL(6,2) DEFAULT 0.00 COMMENT '服务费(元)',
    amount         DECIMAL(10,2) DEFAULT 0.00 COMMENT '订单金额(元)',
    status         TINYINT      DEFAULT 0 COMMENT '0待支付 1已支付 2已完成 3已取消',
    create_time    DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_order_no (order_no),
    KEY idx_user (user_id),
    KEY idx_pile (pile_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单表';

-- ---------------------------------------------------------------------
-- 5. 计费表：一次充电的计费明细，由订单结算时生成
-- ---------------------------------------------------------------------
DROP TABLE IF EXISTS t_billing;
CREATE TABLE t_billing (
    id           INT          NOT NULL AUTO_INCREMENT COMMENT '计费ID',
    order_id     INT          NOT NULL COMMENT '订单ID',
    pile_id      INT          NOT NULL COMMENT '桩位ID',
    start_time   DATETIME     DEFAULT NULL COMMENT '开始时间',
    end_time     DATETIME     DEFAULT NULL COMMENT '结束时间',
    duration_min INT          DEFAULT 0 COMMENT '充电时长(分钟)',
    energy       DECIMAL(6,2) DEFAULT 0.00 COMMENT '充电量(度)',
    unit_price   DECIMAL(6,2) DEFAULT 0.00 COMMENT '单价(元/度)',
    service_fee  DECIMAL(6,2) DEFAULT 0.00 COMMENT '服务费(元)',
    amount       DECIMAL(10,2) DEFAULT 0.00 COMMENT '计费金额(元)',
    create_time  DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (id),
    KEY idx_order (order_id),
    KEY idx_pile (pile_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='计费表';

-- =====================================================================
-- 初始化示例数据
-- =====================================================================
INSERT INTO t_user (username, password, phone, balance) VALUES
('zhangsan', '123456', '13800000001', 200.00),
('lisi',     '123456', '13800000002', 50.00);

INSERT INTO t_pile (pile_name, location, pile_type, power, unit_price, status) VALUES
('A-001', '东区停车场1号位', '快充', 60.0, 1.60, 0),
('A-002', '东区停车场2号位', '快充', 60.0, 1.60, 1),
('B-001', '南区地下车库',   '慢充', 7.0,  1.00, 0),
('B-002', '南区地下车库',   '慢充', 7.0,  1.00, 2);

INSERT INTO t_reservation (user_id, pile_id, start_time, end_time, status) VALUES
(1, 1, '2026-11-03 09:00:00', '2026-11-03 11:00:00', 0);

INSERT INTO t_order (order_no, user_id, pile_id, reservation_id, start_time, end_time, energy, unit_price, service_fee, amount, status) VALUES
('CP20261103001', 2, 2, NULL, '2026-11-02 20:00:00', '2026-11-02 21:00:00', 28.50, 1.60, 2.00, 47.60, 1);

INSERT INTO t_billing (order_id, pile_id, start_time, end_time, duration_min, energy, unit_price, service_fee, amount) VALUES
(1, 2, '2026-11-02 20:00:00', '2026-11-02 21:00:00', 60, 28.50, 1.60, 2.00, 47.60);
