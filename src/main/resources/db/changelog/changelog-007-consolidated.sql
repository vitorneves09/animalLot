--liquibase formatted sql

--changeset vitor:7
-- Consolidated schema - clean version for fresh start

-- Drop old test table if exists
DROP TABLE IF EXISTS test_table CASCADE;

-- Drop existing tables to start fresh (only if running against dirty database)
-- Uncomment these lines ONLY if doing a full reset:
-- DROP TABLE IF EXISTS animal CASCADE;
-- DROP TABLE IF EXISTS lotes CASCADE;

-- Create lotes table (parent)
CREATE TABLE IF NOT EXISTS lotes
(
  id SERIAL PRIMARY KEY,
  nome VARCHAR(255) NOT NULL,
  quantidade BIGINT DEFAULT 0,
  peso_medio DECIMAL(10,2),
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create animal table (child)
CREATE TABLE IF NOT EXISTS animal
(
  id SERIAL PRIMARY KEY,
  lote_id BIGINT NOT NULL,
  peso DECIMAL(10,2) NOT NULL,
  especie VARCHAR(100) NOT NULL,
  data_nascimento DATE,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_animal_lote FOREIGN KEY (lote_id) REFERENCES lotes(id) ON DELETE CASCADE,
  CONSTRAINT chk_peso_positivo CHECK (peso > 0)
);

-- Create index for performance
CREATE INDEX IF NOT EXISTS idx_animal_lote_id ON animal(lote_id);

--rollback DROP INDEX IF EXISTS idx_animal_lote_id;
--rollback DROP TABLE IF EXISTS animal CASCADE;
--rollback DROP TABLE IF EXISTS lotes CASCADE;
