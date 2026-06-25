-- ============================================
-- Test Data for crm_db
-- ============================================
USE crm_db;

-- 1. Users (passwords generated via BCrypt)
-- admin / admin123
-- user1 / 123456
-- user2 / test123
INSERT INTO sys_user (username, password, email, phone, role, status) VALUES
('user1',  '$2a$10$vCkmaIF2hH8pv6LvEJKx.OuKtaT.nmObZfoC4dPG4SWAJLGZZNfK2', 'user1@crm.com', '13800000002', 'USER',  1),
('user2',  '$2a$10$9WW4ow2ju394KWTRkYFtWOKHJdoTTcH/1D/YLo9ybJDXmi9p.uV.C', 'user2@crm.com', '13800000003', 'USER',  1),
('user3',  '$2a$10$vCkmaIF2hH8pv6LvEJKx.OuKtaT.nmObZfoC4dPG4SWAJLGZZNfK2', 'user3@crm.com', '13800000004', 'USER',  0);

-- 2. Customer Categories for user1
INSERT INTO customer_category (category_name, user_id) VALUES
('VIP Customer', 2),
('Regular Customer', 2),
('Potential Customer', 2);

-- 3. Customer Categories for user2
INSERT INTO customer_category (category_name, user_id) VALUES
('Important', 3),
('General', 3);

-- 4. Customers for user1
INSERT INTO customer (name, phone, email, company, address, category_id, user_id, remark) VALUES
('Zhang San',  '13911110001', 'zhangsan@example.com',  'ABC Technology',   'Beijing Haidian',   1, 2, 'Key account, signs annual contract'),
('Li Si',      '13911110002', 'lisi@example.com',      'XYZ Trading',      'Shanghai Pudong',   2, 2, 'Monthly follow-up required'),
('Wang Wu',    '13911110003', 'wangwu@example.com',    'DEF Manufacturing', 'Guangzhou Tianhe',  3, 2, 'New lead from exhibition'),
('Sun Jiu',    '13911110004', 'sunj@example.com',      'GHI Logistics',     'Shenzhen Nanshan',  2, 2, 'Needs logistics solution');

-- 5. Customers for user2
INSERT INTO customer (name, phone, email, company, address, category_id, user_id, remark) VALUES
('Zhao Liu',   '13922220001', 'zhaoliu@example.com',   'MNO Finance',   'Hangzhou Xihu',     4, 3, 'VIP financial client'),
('Qian Qi',    '13922220002', 'qianqi@example.com',    'PQR Retail',    'Chengdu Jinjiang',  5, 3, 'Interested in CRM system');

-- 6. Communication Logs for user1's customers
INSERT INTO communication_log (customer_id, user_id, communication_type, content, communication_time) VALUES
(1, 2, 'PHONE',   'Discussed Q2 cooperation plan. Client wants to upgrade service package.', '2026-06-01 10:30:00'),
(1, 2, 'EMAIL',   'Sent product brochure and quotation. Client replied requesting discount.', '2026-06-03 14:00:00'),
(2, 2, 'MEETING', 'Visited client office. Demonstrated new features. Client expressed interest.', '2026-06-05 09:00:00'),
(2, 2, 'PHONE',   'Follow-up call after meeting. Client needs more time to evaluate.', '2026-06-08 11:00:00'),
(3, 2, 'PHONE',   'First contact. Introduced company services. Client will get back next week.', '2026-06-02 15:30:00'),
(3, 2, 'EMAIL',   'Sent company introduction and case studies.', '2026-06-04 08:00:00'),
(4, 2, 'OTHER',   'WeChat conversation. Client asked about pricing for bulk orders.', '2026-06-07 16:00:00');

-- 7. Communication Logs for user2's customers
INSERT INTO communication_log (customer_id, user_id, communication_type, content, communication_time) VALUES
(5, 3, 'PHONE',   'Quarterly review call. All services running smoothly.', '2026-06-01 10:00:00'),
(5, 3, 'EMAIL',   'Sent quarterly report. No issues raised.', '2026-06-06 09:00:00'),
(6, 3, 'PHONE',   'Client inquired about CRM modules. Scheduled demo for next week.', '2026-06-03 14:30:00');

-- 8. Communication Tasks for user1
INSERT INTO communication_task (customer_id, user_id, task_title, task_description, scheduled_time, reminder_time, status) VALUES
(1, 2, 'Contract renewal negotiation', 'Discuss annual contract renewal with Zhang San. Prepare discount plan.', '2026-06-20 10:00:00', '2026-06-19 09:00:00', 0),
(1, 2, 'Send Q2 service report',       'Compile and send Q2 service usage report to Zhang San.',              '2026-06-15 09:00:00', NULL,                    0),
(2, 2, 'Follow up on evaluation',       'Li Si should have completed evaluation. Call to confirm.',             '2026-06-12 14:00:00', '2026-06-12 10:00:00', 0),
(3, 2, 'Send contract proposal',        'Prepare and send formal contract proposal to Wang Wu.',               '2026-06-18 10:00:00', '2026-06-17 09:00:00', 0),
(4, 2, 'Pricing discussion',            'Follow up on pricing inquiry from WeChat conversation.',              '2026-06-10 15:00:00', '2026-06-10 10:00:00', 1);

-- 9. Communication Tasks for user2
INSERT INTO communication_task (customer_id, user_id, task_title, task_description, scheduled_time, reminder_time, status) VALUES
(5, 3, 'Annual service review',     'Prepare annual review presentation for Zhao Liu.', '2026-06-25 10:00:00', '2026-06-24 09:00:00', 0),
(6, 3, 'CRM system demo',           'Conduct live demo of CRM system for Qian Qi.',      '2026-06-12 10:00:00', '2026-06-12 08:00:00', 0),
(6, 3, 'Send pricing quotation',    'Send detailed pricing quotation after demo.',       '2026-06-13 09:00:00', NULL,                    1);
