-- ============================================
-- 图书管理系统数据库初始化脚本
-- 数据库：library_db
-- 作者：数据库课程设计小组
-- 日期：2026-06-24
-- ============================================

-- 创建数据库
CREATE DATABASE IF NOT EXISTS library_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE library_db;

-- ============================================
-- 1. 用户表 sys_user
-- ============================================
DROP TABLE IF EXISTS sys_user;
CREATE TABLE sys_user (
    user_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '用户ID',
    username VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    password VARCHAR(100) NOT NULL COMMENT '密码（BCrypt加密）',
    real_name VARCHAR(50) COMMENT '真实姓名',
    email VARCHAR(100) COMMENT '邮箱',
    phone VARCHAR(20) COMMENT '电话',
    role TINYINT NOT NULL DEFAULT 2 COMMENT '角色：1-管理员，2-普通用户',
    status TINYINT DEFAULT 1 COMMENT '状态：1-正常，0-禁用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX idx_username (username),
    INDEX idx_role (role)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- ============================================
-- 2. 图书分类表 book_category
-- ============================================
DROP TABLE IF EXISTS book_category;
CREATE TABLE book_category (
    category_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '分类ID',
    category_name VARCHAR(50) NOT NULL COMMENT '分类名称',
    parent_id INT DEFAULT 0 COMMENT '父分类ID，0表示顶级分类',
    sort_order INT DEFAULT 0 COMMENT '排序序号',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX idx_parent_id (parent_id),
    INDEX idx_sort_order (sort_order)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='图书分类表';

-- ============================================
-- 3. 图书表 book
-- ============================================
DROP TABLE IF EXISTS book;
CREATE TABLE book (
    book_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '图书ID',
    isbn VARCHAR(20) UNIQUE COMMENT 'ISBN号',
    title VARCHAR(200) NOT NULL COMMENT '书名',
    author VARCHAR(100) COMMENT '作者',
    publisher VARCHAR(100) COMMENT '出版社',
    publish_date DATE COMMENT '出版日期',
    price DECIMAL(10,2) COMMENT '价格',
    category_id INT COMMENT '分类ID',
    total_stock INT NOT NULL DEFAULT 0 COMMENT '总馆藏量',
    available_stock INT NOT NULL DEFAULT 0 COMMENT '可借数量',
    location VARCHAR(100) COMMENT '存放位置',
    cover_image VARCHAR(500) COMMENT '封面图片URL',
    description TEXT COMMENT '图书简介',
    rating DECIMAL(3,1) DEFAULT 0.0 COMMENT '平均评分',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX idx_title (title),
    INDEX idx_author (author),
    INDEX idx_isbn (isbn),
    INDEX idx_category_id (category_id),
    INDEX idx_available_stock (available_stock),
    FOREIGN KEY (category_id) REFERENCES book_category(category_id) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='图书表';

-- ============================================
-- 4. 借阅记录表 borrow_record
-- ============================================
DROP TABLE IF EXISTS borrow_record;
CREATE TABLE borrow_record (
    record_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '记录ID',
    user_id INT NOT NULL COMMENT '用户ID',
    book_id INT NOT NULL COMMENT '图书ID',
    borrow_date DATE NOT NULL COMMENT '借阅日期',
    due_date DATE NOT NULL COMMENT '应还日期',
    return_date DATE COMMENT '实际归还日期',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '状态：1-借出中，2-已归还，3-已超期',
    remark VARCHAR(200) COMMENT '备注',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX idx_user_id (user_id),
    INDEX idx_book_id (book_id),
    INDEX idx_user_status (user_id, status),
    INDEX idx_borrow_date (borrow_date),
    FOREIGN KEY (user_id) REFERENCES sys_user(user_id) ON DELETE CASCADE,
    FOREIGN KEY (book_id) REFERENCES book(book_id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='借阅记录表';

-- ============================================
-- 5. 评论表 book_comment
-- ============================================
DROP TABLE IF EXISTS book_comment;
CREATE TABLE book_comment (
    comment_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '评论ID',
    book_id INT NOT NULL COMMENT '图书ID',
    user_id INT NOT NULL COMMENT '用户ID',
    content TEXT NOT NULL COMMENT '评论内容',
    rating TINYINT NOT NULL COMMENT '评分：1-5星',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '评论时间',
    INDEX idx_book_id (book_id),
    INDEX idx_user_id (user_id),
    FOREIGN KEY (book_id) REFERENCES book(book_id) ON DELETE CASCADE,
    FOREIGN KEY (user_id) REFERENCES sys_user(user_id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='图书评论表';

-- ============================================
-- 6. 预约表 appointment
-- ============================================
DROP TABLE IF EXISTS appointment;
CREATE TABLE appointment (
    appoint_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '预约ID',
    user_id INT NOT NULL COMMENT '用户ID',
    book_id INT NOT NULL COMMENT '图书ID',
    appoint_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '预约时间',
    notify_status TINYINT DEFAULT 0 COMMENT '通知状态：0-未通知，1-已通知',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '状态：1-待处理，2-已完成，3-已取消',
    remark VARCHAR(200) COMMENT '备注',
    INDEX idx_user_id (user_id),
    INDEX idx_book_id (book_id),
    INDEX idx_status (status),
    FOREIGN KEY (user_id) REFERENCES sys_user(user_id) ON DELETE CASCADE,
    FOREIGN KEY (book_id) REFERENCES book(book_id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='预约表';

-- ============================================
-- 插入测试数据
-- ============================================

-- 插入用户数据（密码均为123456，使用BCrypt加密）
-- BCrypt加密后的123456: $2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH
INSERT INTO sys_user (username, password, real_name, email, phone, role, status) VALUES
('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '系统管理员', 'admin@library.com', '13800138000', 1, 1),
('zhangsan', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '张三', 'zhangsan@example.com', '13900139001', 2, 1),
('lisi', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '李四', 'lisi@example.com', '13900139002', 2, 1),
('wangwu', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '王五', 'wangwu@example.com', '13900139003', 2, 1),
('zhaoliu', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '赵六', 'zhaoliu@example.com', '13900139004', 2, 1);

-- 插入图书分类数据
INSERT INTO book_category (category_name, parent_id, sort_order) VALUES
('计算机科学', 0, 1),
('文学小说', 0, 2),
('历史传记', 0, 3),
('经济管理', 0, 4),
('自然科学', 0, 5),
('编程语言', 1, 1),
('数据库', 1, 2),
('网络技术', 1, 3),
('中国文学', 2, 1),
('外国文学', 2, 2),
('中国历史', 3, 1),
('世界历史', 3, 2);

-- 插入图书数据
INSERT INTO book (isbn, title, author, publisher, publish_date, price, category_id, total_stock, available_stock, location, description, rating) VALUES
('9787111544937', 'Java编程思想（第4版）', 'Bruce Eckel', '机械工业出版社', '2007-06-01', 108.00, 6, 10, 8, 'A区-3排-5列', '本书赢得了全球程序员的广泛赞誉，即使是最晦涩的概念，在Bruce Eckel的文字亲和力和小而直接的编程示例面前也会化解于无形。', 4.8),
('9787115546081', '深入理解计算机系统（第3版）', 'Randal E. Bryant', '人民邮电出版社', '2016-11-01', 139.00, 1, 5, 3, 'A区-1排-2列', '本书从程序员的视角详细阐述计算机系统的本质概念，内容涵盖计算机系统的核心原理和底层机制。', 4.9),
('9787111213826', 'MySQL必知必会', 'Ben Forta', '机械工业出版社', '2009-01-01', 39.00, 7, 15, 12, 'A区-4排-1列', '本书是MySQL的入门经典，内容涵盖MySQL的基本操作、SQL语句、数据查询、数据修改等核心内容。', 4.5),
('9787020002207', '红楼梦', '曹雪芹', '人民文学出版社', '2008-07-01', 59.70, 9, 20, 18, 'B区-2排-3列', '中国古典四大名著之首，清代作家曹雪芹创作的章回体长篇小说，是一部具有世界影响力的人情小说作品。', 4.9),
('9787020042485', '三体', '刘慈欣', '重庆出版社', '2008-01-01', 23.00, 9, 25, 20, 'B区-3排-1列', '《三体》是刘慈欣创作的系列长篇科幻小说，由《三体》、《三体Ⅱ·黑暗森林》、《三体Ⅲ·死神永生》组成。', 4.7),
('9787544253994', '百年孤独', '加西亚·马尔克斯', '南海出版公司', '2011-06-01', 39.50, 10, 12, 10, 'B区-5排-2列', '《百年孤独》是魔幻现实主义文学的代表作，描写了布恩迪亚家族七代人的传奇故事。', 4.8),
('9787100016445', '史记', '司马迁', '中华书局', '1982-11-01', 128.00, 11, 8, 6, 'C区-1排-4列', '《史记》是西汉史学家司马迁撰写的纪传体史书，是中国历史上第一部纪传体通史。', 4.9),
('9787302423287', '计算机网络（第7版）', '谢希仁', '清华大学出版社', '2017-01-01', 45.00, 8, 10, 7, 'A区-2排-3列', '本书是计算机网络课程的经典教材，内容涵盖计算机网络的基本概念、体系结构、协议原理等。', 4.6),
('9787111407010', '算法导论（第3版）', 'Thomas H. Cormen', '机械工业出版社', '2013-01-01', 128.00, 1, 6, 4, 'A区-1排-5列', '《算法导论》是算法领域的经典教材，全面覆盖了算法理论的方方面面。', 4.9),
('9787115357878', 'Python编程：从入门到实践', 'Eric Matthes', '人民邮电出版社', '2016-07-01', 59.00, 6, 18, 15, 'A区-3排-2列', '本书是Python入门的经典教材，内容涵盖Python基础语法、面向对象编程、项目实践等。', 4.7),
('9787111578727', 'Spring实战（第4版）', 'Craig Walls', '机械工业出版社', '2016-04-01', 89.00, 6, 8, 5, 'A区-4排-3列', '本书是Spring框架的经典著作，全面介绍了Spring的核心功能和最佳实践。', 4.6),
('9787302254912', '数据结构（C语言版）', '严蔚敏', '清华大学出版社', '2011-11-01', 35.00, 1, 15, 12, 'A区-2排-1列', '本书是数据结构课程的经典教材，内容涵盖线性表、栈、队列、树、图等基本数据结构。', 4.5);

-- 插入借阅记录数据
INSERT INTO borrow_record (user_id, book_id, borrow_date, due_date, return_date, status, remark) VALUES
(2, 1, '2026-06-01', '2026-07-01', NULL, 1, '正常借阅'),
(2, 3, '2026-05-15', '2026-06-14', NULL, 3, '已超期'),
(2, 5, '2026-04-10', '2026-05-10', '2026-05-08', 2, '按时归还'),
(3, 2, '2026-06-10', '2026-07-10', NULL, 1, '正常借阅'),
(3, 4, '2026-05-20', '2026-06-19', '2026-06-18', 2, '按时归还'),
(3, 6, '2026-03-15', '2026-04-14', '2026-04-20', 2, '超期6天归还'),
(4, 8, '2026-06-05', '2026-07-05', NULL, 1, '正常借阅'),
(4, 10, '2026-05-01', '2026-05-31', '2026-05-28', 2, '提前归还'),
(5, 7, '2026-06-15', '2026-07-15', NULL, 1, '正常借阅'),
(5, 9, '2026-04-20', '2026-05-20', '2026-05-15', 2, '提前归还');

-- 插入评论数据
INSERT INTO book_comment (book_id, user_id, content, rating) VALUES
(1, 2, '非常经典的Java书籍，内容详实，值得反复阅读。', 5),
(1, 3, '虽然有点厚，但是讲得很透彻，适合有一定基础的读者。', 4),
(2, 2, '神书！从程序员的角度讲解计算机系统，受益匪浅。', 5),
(3, 4, '入门必备，内容简洁明了，快速上手MySQL。', 4),
(4, 3, '中国古典文学的巅峰之作，每次读都有新的感悟。', 5),
(5, 5, '国产科幻的骄傲，脑洞大开，强烈推荐！', 5),
(5, 2, '三体三部曲都看完了，第一部最精彩。', 4),
(8, 4, '谢希仁的教材，计算机网络课程的标配。', 4),
(9, 5, '算法领域的圣经，虽然难啃但是很有价值。', 5),
(10, 3, 'Python入门的好书，项目实战部分很实用。', 4);

-- 插入预约数据
INSERT INTO appointment (user_id, book_id, appoint_time, notify_status, status, remark) VALUES
(2, 2, '2026-06-20 10:30:00', 0, 1, '库存不足，等待归还'),
(4, 1, '2026-06-22 14:20:00', 0, 1, '希望尽快能借到'),
(5, 9, '2026-06-18 09:15:00', 1, 2, '已通知用户借阅');

-- ============================================
-- 创建视图：热门图书统计
-- ============================================
CREATE OR REPLACE VIEW v_hot_books AS
SELECT 
    b.book_id,
    b.title,
    b.author,
    b.cover_image,
    COUNT(br.record_id) AS borrow_count,
    b.rating
FROM book b
LEFT JOIN borrow_record br ON b.book_id = br.book_id
GROUP BY b.book_id, b.title, b.author, b.cover_image, b.rating
ORDER BY borrow_count DESC;

-- ============================================
-- 创建存储过程：更新超期借阅记录状态
-- ============================================
DELIMITER //
CREATE PROCEDURE sp_update_overdue_status()
BEGIN
    UPDATE borrow_record 
    SET status = 3 
    WHERE status = 1 AND due_date < CURDATE();
END //
DELIMITER ;

-- ============================================
-- 创建触发器：借阅时自动扣减库存
-- ============================================
DELIMITER //
CREATE TRIGGER tr_after_borrow_insert
AFTER INSERT ON borrow_record
FOR EACH ROW
BEGIN
    IF NEW.status = 1 THEN
        UPDATE book 
        SET available_stock = available_stock - 1 
        WHERE book_id = NEW.book_id;
    END IF;
END //
DELIMITER ;

-- ============================================
-- 创建触发器：归还时自动恢复库存
-- ============================================
DELIMITER //
CREATE TRIGGER tr_after_borrow_update
AFTER UPDATE ON borrow_record
FOR EACH ROW
BEGIN
    IF OLD.status = 1 AND NEW.status IN (2, 3) AND NEW.return_date IS NOT NULL THEN
        UPDATE book 
        SET available_stock = available_stock + 1 
        WHERE book_id = NEW.book_id;
    END IF;
END //
DELIMITER ;

-- 显示数据库表信息
SHOW TABLES;

-- 显示测试数据统计
SELECT '用户数' AS item, COUNT(*) AS count FROM sys_user
UNION ALL
SELECT '分类数', COUNT(*) FROM book_category
UNION ALL
SELECT '图书数', COUNT(*) FROM book
UNION ALL
SELECT '借阅记录数', COUNT(*) FROM borrow_record
UNION ALL
SELECT '评论数', COUNT(*) FROM book_comment
UNION ALL
SELECT '预约数', COUNT(*) FROM appointment;
