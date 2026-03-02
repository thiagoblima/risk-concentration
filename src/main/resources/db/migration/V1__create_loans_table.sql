-- V1__create_loans_table.sql
-- Description: Create loans table with UUID primary key and concentration control fields

BEGIN;

CREATE TABLE loans (
    id UUID PRIMARY KEY,
    amount NUMERIC(19, 2) NOT NULL CHECK (amount > 0),
    uf VARCHAR(2) NOT NULL CHECK (uf IN (
        'AC', 'AL', 'AP', 'AM', 'BA', 'CE', 'DF', 'ES', 'GO', 'MA',
        'MT', 'MS', 'MG', 'PA', 'PB', 'PR', 'PE', 'PI', 'RJ', 'RN',
        'RS', 'RO', 'RR', 'SC', 'SP', 'SE', 'TO'
    )),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Create index for performance on UF queries (concentration calculation)
CREATE INDEX idx_loans_uf ON loans(uf);

-- Create index for created_at for audit queries
CREATE INDEX idx_loans_created_at ON loans(created_at);

-- Add comment to table
COMMENT ON TABLE loans IS 'Stores loan records with geographic concentration control';
COMMENT ON COLUMN loans.id IS 'Unique identifier for the loan';
COMMENT ON COLUMN loans.amount IS 'Loan amount in BRL';
COMMENT ON COLUMN loans.uf IS 'Brazilian state code (UF)';
COMMENT ON COLUMN loans.created_at IS 'Timestamp when the loan was created';

COMMIT;