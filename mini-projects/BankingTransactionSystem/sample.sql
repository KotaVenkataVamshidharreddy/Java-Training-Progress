USE banking_db;
INSERT INTO accounts(account_number,account_holder_name,account_type,balance,status,created_at,updated_at) VALUES
('ACC1001','Mira','SAVINGS',10000,'ACTIVE',NOW(),NOW()),
('ACC1002','Asha','SAVINGS',5000,'ACTIVE',NOW(),NOW()),
('ACC1003','Dev','CURRENT',5000,'ACTIVE',NOW(),NOW()),
('ACC1004','Neha','CURRENT',5000,'ACTIVE',NOW(),NOW()),
('ACC1005','Raj','CURRENT',5000,'ACTIVE',NOW(),NOW());
