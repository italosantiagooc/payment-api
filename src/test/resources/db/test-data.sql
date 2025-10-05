-- Test Data
-- Clean existing data
DELETE FROM transactions;
DELETE FROM wallets;
DELETE FROM users;

-- Reset sequences
ALTER SEQUENCE users_id_seq RESTART WITH 1;
ALTER SEQUENCE wallets_id_seq RESTART WITH 1;
ALTER SEQUENCE transactions_id_seq RESTART WITH 1;

-- Users COMMON
INSERT INTO users (id, full_name, document, email, password, user_type)
VALUES (1, 'João Silva', '12345678901', 'joao@test.com', 'pass', 'COMMON');

INSERT INTO users (id, full_name, document, email, password, user_type)
VALUES (2, 'Maria Santos', '98765432109', 'maria@test.com', 'pass', 'COMMON');

-- Users MERCHANT
INSERT INTO users (id, full_name, document, email, password, user_type)
VALUES (6, 'Loja ABC', '12345678000190', 'loja@test.com', 'pass', 'MERCHANT');

-- Wallets
INSERT INTO wallets (id, user_id, balance)
VALUES (1, 1, 1000.00);

INSERT INTO wallets (id, user_id, balance)
VALUES (2, 2, 500.00);

INSERT INTO wallets (id, user_id, balance)
VALUES (6, 6, 5000.00);
