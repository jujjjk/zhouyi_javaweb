-- ============================================
-- Customer Management System Database Init
-- Database: crm_db
-- ============================================

CREATE DATABASE IF NOT EXISTS crm_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE crm_db;

-- ============================================
-- 1. sys_user
-- ============================================
DROP TABLE IF EXISTS sys_user;
CREATE TABLE sys_user (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT 'User ID',
    username VARCHAR(50) NOT NULL COMMENT 'Username',
    password VARCHAR(255) NOT NULL COMMENT 'Password (BCrypt)',
    email VARCHAR(100) DEFAULT NULL COMMENT 'Email',
    phone VARCHAR(20) DEFAULT NULL COMMENT 'Phone',
    role VARCHAR(20) NOT NULL DEFAULT 'USER' COMMENT 'Role: ADMIN/USER',
    status TINYINT NOT NULL DEFAULT 1 COMMENT 'Status: 0-disabled, 1-enabled',
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Created time',
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Updated time',
    UNIQUE KEY uk_username (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='System User';

-- ============================================
-- 2. customer_category
-- ============================================
DROP TABLE IF EXISTS customer_category;
CREATE TABLE customer_category (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT 'Category ID',
    category_name VARCHAR(50) NOT NULL COMMENT 'Category name',
    user_id BIGINT NOT NULL COMMENT 'Owner user ID',
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Created time',
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Updated time',
    KEY idx_user_id (user_id),
    CONSTRAINT fk_category_user FOREIGN KEY (user_id) REFERENCES sys_user(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Customer Category';

-- ============================================
-- 3. customer
-- ============================================
DROP TABLE IF EXISTS customer;
CREATE TABLE customer (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT 'Customer ID',
    name VARCHAR(50) NOT NULL COMMENT 'Customer name',
    phone VARCHAR(20) DEFAULT NULL COMMENT 'Phone',
    email VARCHAR(100) DEFAULT NULL COMMENT 'Email',
    company VARCHAR(100) DEFAULT NULL COMMENT 'Company',
    address VARCHAR(200) DEFAULT NULL COMMENT 'Address',
    category_id BIGINT DEFAULT NULL COMMENT 'Category ID',
    user_id BIGINT NOT NULL COMMENT 'Owner user ID',
    remark VARCHAR(500) DEFAULT NULL COMMENT 'Remark',
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Created time',
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Updated time',
    KEY idx_user_id (user_id),
    KEY idx_category_id (category_id),
    KEY idx_name (name),
    CONSTRAINT fk_customer_category FOREIGN KEY (category_id) REFERENCES customer_category(id) ON DELETE SET NULL,
    CONSTRAINT fk_customer_user FOREIGN KEY (user_id) REFERENCES sys_user(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Customer';

-- ============================================
-- 4. communication_log
-- ============================================
DROP TABLE IF EXISTS communication_log;
CREATE TABLE communication_log (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT 'Log ID',
    customer_id BIGINT NOT NULL COMMENT 'Customer ID',
    user_id BIGINT NOT NULL COMMENT 'Owner user ID',
    communication_type VARCHAR(20) NOT NULL DEFAULT 'OTHER' COMMENT 'Type: PHONE/EMAIL/MEETING/OTHER',
    content TEXT NOT NULL COMMENT 'Content',
    communication_time DATETIME NOT NULL COMMENT 'Communication time',
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Created time',
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Updated time',
    KEY idx_customer_id (customer_id),
    KEY idx_user_id (user_id),
    KEY idx_communication_time (communication_time),
    CONSTRAINT fk_log_customer FOREIGN KEY (customer_id) REFERENCES customer(id) ON DELETE CASCADE,
    CONSTRAINT fk_log_user FOREIGN KEY (user_id) REFERENCES sys_user(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Communication Log';

-- ============================================
-- 5. communication_task
-- ============================================
DROP TABLE IF EXISTS communication_task;
CREATE TABLE communication_task (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT 'Task ID',
    customer_id BIGINT NOT NULL COMMENT 'Customer ID',
    user_id BIGINT NOT NULL COMMENT 'Owner user ID',
    task_title VARCHAR(100) NOT NULL COMMENT 'Task title',
    task_description TEXT DEFAULT NULL COMMENT 'Task description',
    scheduled_time DATETIME NOT NULL COMMENT 'Scheduled time',
    reminder_time DATETIME DEFAULT NULL COMMENT 'Reminder time',
    status TINYINT NOT NULL DEFAULT 0 COMMENT 'Status: 0-pending, 1-completed, 2-cancelled',
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Created time',
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Updated time',
    KEY idx_customer_id (customer_id),
    KEY idx_user_id (user_id),
    KEY idx_scheduled_time (scheduled_time),
    KEY idx_reminder_time (reminder_time),
    KEY idx_status (status),
    CONSTRAINT fk_task_customer FOREIGN KEY (customer_id) REFERENCES customer(id) ON DELETE CASCADE,
    CONSTRAINT fk_task_user FOREIGN KEY (user_id) REFERENCES sys_user(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Communication Task';

-- Default admin account created by DataInitializer on first startup
-- Username: admin  Password: admin123
