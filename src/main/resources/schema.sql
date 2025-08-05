CREATE TABLE IF NOT EXISTS accounts (
    account_id        INTEGER PRIMARY KEY,
    account_number    VARCHAR(20) UNIQUE NOT NULL,
    owner_name        VARCHAR(100) NOT NULL,
    account_type      VARCHAR(20) NOT NULL,
    balance           DECIMAL(15,2) NOT NULL DEFAULT 0.00,
    currency          VARCHAR(3) NOT NULL DEFAULT 'USD',
    status            VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    created_at        TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT chk_account_type CHECK (account_type IN (
        'SAVINGS',
        'CHECKING',
        'BUSINESS',
        'JOINT',
        'STUDENT',
        'CREDIT',
        'INVESTMENT',
        'RETIREMENT',
        'LOAN',
        'FIXED_DEPOSIT'
    )),

    CONSTRAINT chk_balance_non_negative CHECK (balance >= 0)
);

CREATE TABLE IF NOT EXISTS transactions (
    transaction_id    INTEGER PRIMARY KEY,
    account_id        INTEGER NOT NULL,
    transaction_type  VARCHAR(10) NOT NULL,
    amount            DECIMAL(15,2) NOT NULL,
    description       VARCHAR(255),
    transaction_date  TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_account
        FOREIGN KEY (account_id)
        REFERENCES accounts(account_id),

    CONSTRAINT chk_transaction_type CHECK (transaction_type IN (
        'DEPOSIT',
        'WITHDRAW'
    )),

    CONSTRAINT chk_amount_positive CHECK (amount > 0)
);
