-- 用户表（username 为主键，无自增 id）
CREATE TABLE IF NOT EXISTS user_table (
    username VARCHAR(50) NOT NULL PRIMARY KEY,
    password VARCHAR(100) NOT NULL,
    user_state VARCHAR(20) DEFAULT '正常',
    email VARCHAR(100),
    age INT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 初始化测试数据（INSERT IGNORE 避免重复插入）
INSERT IGNORE INTO user_table (username, password, user_state, email, age) VALUES ('admin', '123456', '正常', 'admin@example.com', 30);
INSERT IGNORE INTO user_table (username, password, user_state, email, age) VALUES ('张三', '123456', '正常', 'zhangsan@example.com', 25);
INSERT IGNORE INTO user_table (username, password, user_state, email, age) VALUES ('李四', '123456', '冻结', 'lisi@example.com', 28);
