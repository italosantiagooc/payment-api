-- Schema SQL - Payment Application
-- Criação das tabelas e constraints

-- Table: users
CREATE TABLE IF NOT EXISTS users (
    id BIGSERIAL PRIMARY KEY,
    full_name VARCHAR(255) NOT NULL,
    document VARCHAR(20) NOT NULL,
    email VARCHAR(255) NOT NULL,
    password VARCHAR(255) NOT NULL,
    user_type VARCHAR(20) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uk_user_document_email UNIQUE (document, email)
);

-- Table: wallets
CREATE TABLE IF NOT EXISTS wallets (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL,
    balance DECIMAL(19, 2) NOT NULL DEFAULT 0.00,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_wallets_user FOREIGN KEY (user_id) REFERENCES users(id),
    CONSTRAINT uk_wallets_user_id UNIQUE (user_id)
);

-- Index for wallets.user_id (for pessimistic locking performance)
CREATE INDEX IF NOT EXISTS idx_wallets_user_id ON wallets(user_id);

-- Table: transactions
CREATE TABLE IF NOT EXISTS transactions (
    id BIGSERIAL PRIMARY KEY,
    payer_id BIGINT NOT NULL,
    payee_id BIGINT NOT NULL,
    amount DECIMAL(19, 2) NOT NULL,
    status VARCHAR(50) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_transaction_payer FOREIGN KEY (payer_id) REFERENCES users(id),
    CONSTRAINT fk_transaction_payee FOREIGN KEY (payee_id) REFERENCES users(id)
);

-- Indexes for transaction queries
CREATE INDEX IF NOT EXISTS idx_transaction_payer_id ON transactions(payer_id);
CREATE INDEX IF NOT EXISTS idx_transaction_payee_id ON transactions(payee_id);
CREATE INDEX IF NOT EXISTS idx_transaction_status ON transactions(status);
