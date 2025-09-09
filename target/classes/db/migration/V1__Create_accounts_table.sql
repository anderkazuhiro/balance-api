-- Create accounts table
CREATE TABLE accounts (
    id VARCHAR(36) PRIMARY KEY,
    owner_id VARCHAR(36) NOT NULL,
    balance_amount DECIMAL(19,2) NOT NULL,
    balance_currency VARCHAR(3) NOT NULL,
    status VARCHAR(20) NOT NULL,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);

-- Create indexes for performance
CREATE INDEX idx_account_owner_id ON accounts(owner_id);
CREATE INDEX idx_account_status ON accounts(status);
CREATE INDEX idx_account_owner_status ON accounts(owner_id, status);
