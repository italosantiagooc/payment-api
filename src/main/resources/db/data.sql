-- Data SQL - Payment Application
-- Dados fictícios para testes

TRUNCATE TABLE transactions CASCADE;
TRUNCATE TABLE wallets CASCADE;
TRUNCATE TABLE users CASCADE;

ALTER SEQUENCE users_id_seq RESTART WITH 1;
ALTER SEQUENCE wallets_id_seq RESTART WITH 1;
ALTER SEQUENCE transactions_id_seq RESTART WITH 1;

-- ========================================
-- USUÁRIOS COMUNS (COMMON)
-- ========================================

INSERT INTO users (full_name, document, email, password, user_type, created_at, updated_at)
VALUES ('João Silva', '12345678901', 'joao.silva@email.com', '$2a$10$N9qo8uLOickgx2ZMRZoMye', 'COMMON', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO users (full_name, document, email, password, user_type, created_at, updated_at)
VALUES ('Maria Santos', '98765432109', 'maria.santos@email.com', '$2a$10$N9qo8uLOickgx2ZMRZoMye', 'COMMON', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO users (full_name, document, email, password, user_type, created_at, updated_at)
VALUES ('Pedro Oliveira', '11122233344', 'pedro.oliveira@email.com', '$2a$10$N9qo8uLOickgx2ZMRZoMye', 'COMMON', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO users (full_name, document, email, password, user_type, created_at, updated_at)
VALUES ('Ana Costa', '55566677788', 'ana.costa@email.com', '$2a$10$N9qo8uLOickgx2ZMRZoMye', 'COMMON', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO users (full_name, document, email, password, user_type, created_at, updated_at)
VALUES ('Carlos Ferreira', '99988877766', 'carlos.ferreira@email.com', '$2a$10$N9qo8uLOickgx2ZMRZoMye', 'COMMON', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- ========================================
-- COMERCIANTES (MERCHANT)
-- ========================================

INSERT INTO users (full_name, document, email, password, user_type, created_at, updated_at)
VALUES ('Supermercado ABC', '12345678000190', 'vendas@supermercadoabc.com', '$2a$10$N9qo8uLOickgx2ZMRZoMye', 'MERCHANT', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO users (full_name, document, email, password, user_type, created_at, updated_at)
VALUES ('Loja Tech XYZ', '98765432000111', 'contato@lojatechxyz.com', '$2a$10$N9qo8uLOickgx2ZMRZoMye', 'MERCHANT', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO users (full_name, document, email, password, user_type, created_at, updated_at)
VALUES ('Restaurante Sabor & Arte', '11122233000144', 'pedidos@saborarte.com', '$2a$10$N9qo8uLOickgx2ZMRZoMye', 'MERCHANT', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO users (full_name, document, email, password, user_type, created_at, updated_at)
VALUES ('Farmácia Saúde Total', '55566677000188', 'atendimento@saudetotal.com', '$2a$10$N9qo8uLOickgx2ZMRZoMye', 'MERCHANT', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO users (full_name, document, email, password, user_type, created_at, updated_at)
VALUES ('Loja de Roupas Fashion Store', '99988877000166', 'vendas@fashionstore.com', '$2a$10$N9qo8uLOickgx2ZMRZoMye', 'MERCHANT', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- ========================================
-- CARTEIRAS (walletsS)
-- ========================================

INSERT INTO wallets (user_id, balance, created_at, updated_at)
VALUES (1, 1000.00, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO wallets (user_id, balance, created_at, updated_at)
VALUES (2, 500.50, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO wallets (user_id, balance, created_at, updated_at)
VALUES (3, 2500.75, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO wallets (user_id, balance, created_at, updated_at)
VALUES (4, 150.25, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO wallets (user_id, balance, created_at, updated_at)
VALUES (5, 750.00, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO wallets (user_id, balance, created_at, updated_at)
VALUES (6, 5000.00, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO wallets (user_id, balance, created_at, updated_at)
VALUES (7, 3200.50, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO wallets (user_id, balance, created_at, updated_at)
VALUES (8, 1800.75, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO wallets (user_id, balance, created_at, updated_at)
VALUES (9, 950.00, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO wallets (user_id, balance, created_at, updated_at)
VALUES (10, 4200.25, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- ========================================
-- TRANSAÇÕES DE EXEMPLO (COMPLETED)
-- ========================================
INSERT INTO transactions (payer_id, payee_id, amount, status, transaction_date, created_at, updated_at)
VALUES (1, 6, 100.00, 'COMPLETED', CURRENT_TIMESTAMP - INTERVAL '5 days', CURRENT_TIMESTAMP - INTERVAL '5 days', CURRENT_TIMESTAMP - INTERVAL '5 days');

INSERT INTO transactions (payer_id, payee_id, amount, status, transaction_date, created_at, updated_at)
VALUES (2, 7, 250.00, 'COMPLETED', CURRENT_TIMESTAMP - INTERVAL '4 days', CURRENT_TIMESTAMP - INTERVAL '4 days', CURRENT_TIMESTAMP - INTERVAL '4 days');

INSERT INTO transactions (payer_id, payee_id, amount, status, transaction_date, created_at, updated_at)
VALUES (3, 8, 85.50, 'COMPLETED', CURRENT_TIMESTAMP - INTERVAL '3 days', CURRENT_TIMESTAMP - INTERVAL '3 days', CURRENT_TIMESTAMP - INTERVAL '3 days');

INSERT INTO transactions (payer_id, payee_id, amount, status, transaction_date, created_at, updated_at)
VALUES (4, 9, 45.75, 'COMPLETED', CURRENT_TIMESTAMP - INTERVAL '2 days', CURRENT_TIMESTAMP - INTERVAL '2 days', CURRENT_TIMESTAMP - INTERVAL '2 days');

INSERT INTO transactions (payer_id, payee_id, amount, status, transaction_date, created_at, updated_at)
VALUES (5, 10, 320.00, 'COMPLETED', CURRENT_TIMESTAMP - INTERVAL '1 day', CURRENT_TIMESTAMP - INTERVAL '1 day', CURRENT_TIMESTAMP - INTERVAL '1 day');

INSERT INTO transactions (payer_id, payee_id, amount, status, transaction_date, created_at, updated_at)
VALUES (1, 7, 50.00, 'COMPLETED', CURRENT_TIMESTAMP - INTERVAL '12 hours', CURRENT_TIMESTAMP - INTERVAL '12 hours', CURRENT_TIMESTAMP - INTERVAL '12 hours');

-- ========================================
-- TRANSAÇÕES FALHADAS (FAILED)
-- ========================================
INSERT INTO transactions (payer_id, payee_id, amount, status, transaction_date, created_at, updated_at)
VALUES (2, 6, 1000.00, 'FAILED', CURRENT_TIMESTAMP - INTERVAL '6 hours', CURRENT_TIMESTAMP - INTERVAL '6 hours', CURRENT_TIMESTAMP - INTERVAL '6 hours');

INSERT INTO transactions (payer_id, payee_id, amount, status, transaction_date, created_at, updated_at)
VALUES (3, 10, 500.00, 'FAILED', CURRENT_TIMESTAMP - INTERVAL '3 hours', CURRENT_TIMESTAMP - INTERVAL '3 hours', CURRENT_TIMESTAMP - INTERVAL '3 hours');
