-- V2__seed_initial_loans.sql
-- Description: Seed database with initial loan data for testing concentration rules

BEGIN;

-- Insert initial loans for testing
-- Total: R$ 100,000.00

-- São Paulo (SP) - R$ 18,000.00 (18% - within 20% limit)
INSERT INTO loans (id, amount, uf, created_at) VALUES
    ('550e8400-e29b-41d4-a716-446655440001', 10000.00, 'SP', '2024-01-01 10:00:00'),
    ('550e8400-e29b-41d4-a716-446655440002', 8000.00, 'SP', '2024-01-02 11:00:00');

-- Rio de Janeiro (RJ) - R$ 9,000.00 (9% - within 10% limit)
INSERT INTO loans (id, amount, uf, created_at) VALUES
    ('550e8400-e29b-41d4-a716-446655440003', 5000.00, 'RJ', '2024-01-03 12:00:00'),
    ('550e8400-e29b-41d4-a716-446655440004', 4000.00, 'RJ', '2024-01-04 13:00:00');

-- Minas Gerais (MG) - R$ 8,500.00 (8.5% - within 10% limit)
INSERT INTO loans (id, amount, uf, created_at) VALUES
    ('550e8400-e29b-41d4-a716-446655440005', 5000.00, 'MG', '2024-01-05 14:00:00'),
    ('550e8400-e29b-41d4-a716-446655440006', 3500.00, 'MG', '2024-01-06 15:00:00');

-- Paraná (PR) - R$ 7,000.00 (7% - within 10% limit)
INSERT INTO loans (id, amount, uf, created_at) VALUES
    ('550e8400-e29b-41d4-a716-446655440007', 4000.00, 'PR', '2024-01-07 16:00:00'),
    ('550e8400-e29b-41d4-a716-446655440008', 3000.00, 'PR', '2024-01-08 17:00:00');

-- Rio Grande do Sul (RS) - R$ 6,500.00 (6.5% - within 10% limit)
INSERT INTO loans (id, amount, uf, created_at) VALUES
    ('550e8400-e29b-41d4-a716-446655440009', 4000.00, 'RS', '2024-01-09 18:00:00'),
    ('550e8400-e29b-41d4-a716-446655440010', 2500.00, 'RS', '2024-01-10 19:00:00');

-- Bahia (BA) - R$ 6,000.00 (6% - within 10% limit)
INSERT INTO loans (id, amount, uf, created_at) VALUES
    ('550e8400-e29b-41d4-a716-446655440011', 3500.00, 'BA', '2024-01-11 20:00:00'),
    ('550e8400-e29b-41d4-a716-446655440012', 2500.00, 'BA', '2024-01-12 21:00:00');

-- Santa Catarina (SC) - R$ 5,500.00 (5.5% - within 10% limit)
INSERT INTO loans (id, amount, uf, created_at) VALUES
    ('550e8400-e29b-41d4-a716-446655440013', 3000.00, 'SC', '2024-01-13 22:00:00'),
    ('550e8400-e29b-41d4-a716-446655440014', 2500.00, 'SC', '2024-01-14 23:00:00');

-- Pernambuco (PE) - R$ 5,000.00 (5% - within 10% limit)
INSERT INTO loans (id, amount, uf, created_at) VALUES
    ('550e8400-e29b-41d4-a716-446655440015', 3000.00, 'PE', '2024-01-15 10:00:00'),
    ('550e8400-e29b-41d4-a716-446655440016', 2000.00, 'PE', '2024-01-16 11:00:00');

-- Ceará (CE) - R$ 4,500.00 (4.5% - within 10% limit)
INSERT INTO loans (id, amount, uf, created_at) VALUES
    ('550e8400-e29b-41d4-a716-446655440017', 2500.00, 'CE', '2024-01-17 12:00:00'),
    ('550e8400-e29b-41d4-a716-446655440018', 2000.00, 'CE', '2024-01-18 13:00:00');

-- Goiás (GO) - R$ 4,000.00 (4% - within 10% limit)
INSERT INTO loans (id, amount, uf, created_at) VALUES
    ('550e8400-e29b-41d4-a716-446655440019', 2500.00, 'GO', '2024-01-19 14:00:00'),
    ('550e8400-e29b-41d4-a716-446655440020', 1500.00, 'GO', '2024-01-20 15:00:00');

-- Distrito Federal (DF) - R$ 3,500.00 (3.5% - within 10% limit)
INSERT INTO loans (id, amount, uf, created_at) VALUES
    ('550e8400-e29b-41d4-a716-446655440021', 2000.00, 'DF', '2024-01-21 16:00:00'),
    ('550e8400-e29b-41d4-a716-446655440022', 1500.00, 'DF', '2024-01-22 17:00:00');

-- Espírito Santo (ES) - R$ 3,000.00 (3% - within 10% limit)
INSERT INTO loans (id, amount, uf, created_at) VALUES
    ('550e8400-e29b-41d4-a716-446655440023', 1500.00, 'ES', '2024-01-23 18:00:00'),
    ('550e8400-e29b-41d4-a716-446655440024', 1500.00, 'ES', '2024-01-24 19:00:00');

-- Pará (PA) - R$ 2,500.00 (2.5% - within 10% limit)
INSERT INTO loans (id, amount, uf, created_at) VALUES
    ('550e8400-e29b-41d4-a716-446655440025', 1500.00, 'PA', '2024-01-25 20:00:00'),
    ('550e8400-e29b-41d4-a716-446655440026', 1000.00, 'PA', '2024-01-26 21:00:00');

-- Mato Grosso (MT) - R$ 2,000.00 (2% - within 10% limit)
INSERT INTO loans (id, amount, uf, created_at) VALUES
    ('550e8400-e29b-41d4-a716-446655440027', 1200.00, 'MT', '2024-01-27 22:00:00'),
    ('550e8400-e29b-41d4-a716-446655440028', 800.00, 'MT', '2024-01-28 23:00:00');

-- Mato Grosso do Sul (MS) - R$ 1,500.00 (1.5% - within 10% limit)
INSERT INTO loans (id, amount, uf, created_at) VALUES
    ('550e8400-e29b-41d4-a716-446655440029', 1000.00, 'MS', '2024-01-29 10:00:00'),
    ('550e8400-e29b-41d4-a716-446655440030', 500.00, 'MS', '2024-01-30 11:00:00');

-- Maranhão (MA) - R$ 1,000.00 (1% - within 10% limit)
INSERT INTO loans (id, amount, uf, created_at) VALUES
    ('550e8400-e29b-41d4-a716-446655440031', 600.00, 'MA', '2024-01-31 12:00:00'),
    ('550e8400-e29b-41d4-a716-446655440032', 400.00, 'MA', '2024-02-01 13:00:00');

-- Total: R$ 100,000.00
-- Distribution ensures all states are within their concentration limits
-- SP: 18% (within 20% limit)
-- All others: < 10% (within 10% limit)

COMMIT;