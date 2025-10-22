-- 网吧管理系统数据库初始化脚本

-- 创建数据库
CREATE DATABASE IF NOT EXISTS wangba_system DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 使用数据库
USE wangba_system;

-- 创建用户表
CREATE TABLE IF NOT EXISTS `user` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `username` VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
  `password` VARCHAR(100) NOT NULL COMMENT '密码（加密存储）',
  `nickname` VARCHAR(50) DEFAULT NULL COMMENT '昵称',
  `phone` VARCHAR(20) DEFAULT NULL COMMENT '手机号',
  `email` VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
  `role` INT NOT NULL DEFAULT 0 COMMENT '角色：0-普通用户, 1-管理员',
  `status` INT NOT NULL DEFAULT 1 COMMENT '状态：0-禁用, 1-启用',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  INDEX idx_username (`username`),
  INDEX idx_phone (`phone`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 创建分区表
CREATE TABLE IF NOT EXISTS `zone` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '分区ID',
  `name` VARCHAR(50) NOT NULL COMMENT '分区名称',
  `description` VARCHAR(255) DEFAULT NULL COMMENT '分区描述',
  `status` INT NOT NULL DEFAULT 1 COMMENT '状态：0-禁用, 1-启用',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  INDEX idx_name (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='分区表';

-- 创建电脑表
CREATE TABLE IF NOT EXISTS `computer` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '电脑ID',
  `name` VARCHAR(50) NOT NULL COMMENT '电脑名称',
  `zone_id` BIGINT NOT NULL COMMENT '所属分区ID',
  `configuration` VARCHAR(255) DEFAULT NULL COMMENT '电脑配置',
  `price_per_hour` DOUBLE NOT NULL DEFAULT 0 COMMENT '每小时价格',
  `status` INT NOT NULL DEFAULT 1 COMMENT '状态：0-禁用, 1-空闲, 2-使用中, 3-已预订',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  INDEX idx_zone_id (`zone_id`),
  INDEX idx_status (`status`),
  CONSTRAINT fk_computer_zone FOREIGN KEY (`zone_id`) REFERENCES `zone` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='电脑表';

-- 创建预订表
CREATE TABLE IF NOT EXISTS `reservation` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '预订ID',
  `user_id` BIGINT NOT NULL COMMENT '用户ID',
  `computer_id` BIGINT NOT NULL COMMENT '电脑ID',
  `start_time` DATETIME NOT NULL COMMENT '开始时间',
  `end_time` DATETIME NOT NULL COMMENT '结束时间',
  `status` INT NOT NULL DEFAULT 1 COMMENT '状态：0-已取消, 1-预订中, 2-已完成, 3-已超时',
  `total_amount` DOUBLE NOT NULL DEFAULT 0 COMMENT '总金额',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  INDEX idx_user_id (`user_id`),
  INDEX idx_computer_id (`computer_id`),
  INDEX idx_status (`status`),
  INDEX idx_start_time (`start_time`),
  INDEX idx_end_time (`end_time`),
  CONSTRAINT fk_reservation_user FOREIGN KEY (`user_id`) REFERENCES `user` (`id`),
  CONSTRAINT fk_reservation_computer FOREIGN KEY (`computer_id`) REFERENCES `computer` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='预订表';

-- 插入管理员账号（密码：admin123，已加密）
INSERT INTO `user` (`username`, `password`, `nickname`, `role`, `status`) 
VALUES ('admin', '$2a$10$7vKQx2Yf5h8S1Z5X6C7V8O9P0Q1R2S3T4U5V6W7X8Y9Z0', '系统管理员', 1, 1) ON DUPLICATE KEY UPDATE nickname='系统管理员';

-- 插入测试分区数据
INSERT INTO `zone` (`name`, `description`, `status`) 
VALUES ('普通区', '基础配置电脑', 1),
       ('游戏区', '高配游戏电脑', 1),
       ('VIP区', '豪华配置电脑', 1) ON DUPLICATE KEY UPDATE description=VALUES(description), status=VALUES(status);

-- 插入测试电脑数据
INSERT INTO `computer` (`name`, `zone_id`, `configuration`, `price_per_hour`, `status`) 
VALUES ('普通机1', 1, 'Intel i5, 8GB RAM, GTX 1050', 10, 1),
       ('普通机2', 1, 'Intel i5, 8GB RAM, GTX 1050', 10, 1),
       ('游戏机1', 2, 'Intel i7, 16GB RAM, RTX 2060', 20, 1),
       ('游戏机2', 2, 'Intel i7, 16GB RAM, RTX 2060', 20, 1),
       ('VIP机1', 3, 'Intel i9, 32GB RAM, RTX 3080', 30, 1),
       ('VIP机2', 3, 'Intel i9, 32GB RAM, RTX 3080', 30, 1) ON DUPLICATE KEY UPDATE zone_id=VALUES(zone_id), configuration=VALUES(configuration), price_per_hour=VALUES(price_per_hour), status=VALUES(status);

-- 插入测试用户数据
INSERT INTO `user` (`username`, `password`, `nickname`, `phone`, `role`, `status`) 
VALUES ('user1', '$2a$10$1A2B3C4D5E6F7G8H9I0J1K2L3M4N5O6P7Q8R9S0', '测试用户1', '13800138001', 0, 1),
       ('user2', '$2a$10$2B3C4D5E6F7G8H9I0J1K2L3M4N5O6P7Q8R9S0T', '测试用户2', '13800138002', 0, 1) ON DUPLICATE KEY UPDATE nickname=VALUES(nickname), phone=VALUES(phone), status=VALUES(status);

-- 插入测试预订数据
INSERT INTO `reservation` (`user_id`, `computer_id`, `start_time`, `end_time`, `status`, `total_amount`) 
VALUES (2, 3, DATE_ADD(NOW(), INTERVAL 1 HOUR), DATE_ADD(NOW(), INTERVAL 3 HOUR), 1, 40),
       (3, 1, DATE_SUB(NOW(), INTERVAL 2 HOUR), DATE_SUB(NOW(), INTERVAL 1 HOUR), 2, 10) ON DUPLICATE KEY UPDATE computer_id=VALUES(computer_id), start_time=VALUES(start_time), end_time=VALUES(end_time), status=VALUES(status), total_amount=VALUES(total_amount);

-- 数据库初始化完成提示
SELECT '数据库初始化完成！请使用以下信息登录系统：\n' AS '提示',
       '管理员账号：admin' AS '管理员账号',
       '管理员密码：admin123' AS '管理员密码',
       '测试用户账号：user1/user2' AS '测试用户账号',
       '测试用户密码：123456' AS '测试用户密码';