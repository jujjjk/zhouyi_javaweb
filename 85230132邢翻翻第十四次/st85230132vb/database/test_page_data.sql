-- ============================================
-- Test Page Data - admin + extra customers
-- ============================================
USE crm_db;

-- 1. Categories for admin (user_id=1)
INSERT INTO customer_category (category_name, user_id) VALUES
('Key Account', 1),
('Standard Client', 1),
('Trial Client', 1);

-- 2. Customers for admin (user_id=1)
INSERT INTO customer (name, phone, email, company, address, category_id, user_id, remark) VALUES
('Chen Wei',    '13900001001', 'chenwei@example.com',    'Cloud Net Tech',     'Beijing Chaoyang',   6, 1, 'Annual contract worth 2M, key partner'),
('Lin Yue',     '13900001002', 'linyue@example.com',     'Eastar Electronics', 'Shanghai Jingan',    7, 1, 'Quoted for ERP integration project'),
('Huang Ming',  '13900001003', 'huangming@example.com',  'Fenghuang Media',    'Guangzhou Zhujiang', 6, 1, 'Referred by Chen Wei, potential upsell'),
('Zhou Fang',   '13900001004', 'zhoufang@example.com',   'Northstar Energy',   'Tianjin Binhai',     8, 1, '14-day trial, needs demo by end of month'),
('Wu Lei',      '13900001005', 'wulei@example.com',      'Jinling Pharma',     'Nanjing Gulou',      7, 1, 'Compliance review required before signing'),
('Zheng Xin',   '13900001006', 'zhengxin@example.com',   'Blue Ocean Trade',   'Shenzhen Futian',    8, 1, 'Startup, budget 50k, fast decision cycle');

-- 3. Categories for user1 (extra)
INSERT INTO customer_category (category_name, user_id) VALUES
('Dormant', 2);

-- 4. Extra customers for user1
INSERT INTO customer (name, phone, email, company, address, category_id, user_id, remark) VALUES
('Ma Chao',     '13911110005', 'machao@example.com',     'Sunrise Education',  'Wuhan Wuchang',      9, 2, 'Unresponsive for 3 months, needs reactivation'),
('Luo Yan',     '13911110006', 'luoyan@example.com',     'Golden Bridge Law',  'Hangzhou Xihu',      2, 2, 'Legal firm, annual retainer discussion');

-- 5. Extra customers for user2
INSERT INTO customer (name, phone, email, company, address, category_id, user_id, remark) VALUES
('Xu Jie',      '13922220003', 'xujie@example.com',     'Swift Delivery',    'Chongqing Yuzhong',  5, 3, 'Logistics client, recurring monthly orders'),
('He Fang',     '13922220004', 'hefang@example.com',     'Lakeside Hotel',    'Suzhou Gusu',        4, 3, 'Hotel group, multi-property CRM inquiry');

-- 6. Communication Logs for admin's customers
INSERT INTO communication_log (customer_id, user_id, communication_type, content, communication_time) VALUES
(7,  1, 'MEETING', 'Quarterly business review with Chen Wei. Discussed 2026 roadmap and expansion plan.', '2026-06-01 09:00:00'),
(7,  1, 'EMAIL',   'Sent contract renewal draft. Chen Wei requested minor adjustments to SLA terms.',      '2026-06-05 14:00:00'),
(8,  1, 'PHONE',   'Lin Yue confirmed receiving proposal. Pricing needs internal approval.',                '2026-06-03 10:30:00'),
(9,  1, 'PHONE',   'Huang Ming introduced by Chen Wei. Scheduled first meeting for next week.',             '2026-06-02 16:00:00'),
(9,  1, 'MEETING', 'First meeting with Huang Ming. Positive feedback on product demo.',                     '2026-06-10 14:00:00'),
(10, 1, 'EMAIL',   'Zhou Fang activated trial account. Sent onboarding guide and training materials.',      '2026-06-04 11:00:00'),
(10, 1, 'PHONE',   'Follow-up call with Zhou Fang. Trial running well, minor UI question answered.',        '2026-06-08 15:30:00'),
(11, 1, 'OTHER',   'WeChat: Wu Lei sent compliance checklist. Forwarded to legal team for review.',         '2026-06-06 09:00:00'),
(12, 1, 'PHONE',   'Zheng Xin called to discuss pricing. Will respond after discussing with co-founder.',   '2026-06-07 11:00:00');

-- 7. Communication Logs for extra customers
INSERT INTO communication_log (customer_id, user_id, communication_type, content, communication_time) VALUES
(13, 2, 'EMAIL',   'Sent re-engagement email to Ma Chao. No response yet.',                                  '2026-06-09 08:00:00'),
(14, 2, 'PHONE',   'Luo Yan interested in annual retainer. Sent contract for review.',                       '2026-06-05 15:00:00'),
(15, 3, 'MEETING', 'Site visit to Swift Delivery warehouse. Discussed integration requirements.',            '2026-06-04 10:00:00'),
(16, 3, 'PHONE',   'He Fang requested multi-property demo. Scheduled for end of month.',                     '2026-06-07 14:00:00');

-- 8. Communication Tasks for admin
INSERT INTO communication_task (customer_id, user_id, task_title, task_description, scheduled_time, reminder_time, status) VALUES
(7,  1, 'Finalize contract renewal',   'Confirm SLA changes with Chen Wei and send final contract.',             '2026-06-25 10:00:00', '2026-06-24 09:00:00', 0),
(8,  1, 'Follow up on pricing approval', 'Call Lin Yue to check if pricing was approved internally.',            '2026-06-15 14:00:00', '2026-06-15 10:00:00', 0),
(10, 1, 'Schedule trial review',        'Arrange demo call with Zhou Fang to review trial progress.',            '2026-06-14 10:00:00', NULL,                    0),
(11, 1, 'Compliance documents',         'Send compliance documents to Wu Lei after legal review completed.',     '2026-06-18 09:00:00', '2026-06-17 09:00:00', 0),
(12, 1, 'Send formal quotation',        'Prepare and send formal quotation to Zheng Xin after budget confirmed.','2026-06-12 16:00:00', '2026-06-12 10:00:00', 1),
(9,  1, 'Arrange second demo',          'Schedule a technical deep-dive demo for Huang Ming and their IT team.',  '2026-06-22 10:00:00', NULL,                    0);

-- 9. Communication Tasks for extra customers
INSERT INTO communication_task (customer_id, user_id, task_title, task_description, scheduled_time, reminder_time, status) VALUES
(13, 2, 'Re-engage dormant client',    'Call Ma Chao directly if no email response by Friday.',                     '2026-06-16 10:00:00', '2026-06-16 08:00:00', 0),
(14, 2, 'Contract signing follow-up',  'Follow up with Luo Yan on contract status.',                                '2026-06-13 15:00:00', NULL,                    1),
(15, 3, 'Integration project kickoff', 'Start Swift Delivery integration project. Coordinate with dev team.',       '2026-06-20 09:00:00', '2026-06-19 09:00:00', 0);
