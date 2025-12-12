--liquibase formatted sql

--changeset vitor:6
-- 1. Renomear coluna data_nascimento para data_nascimento
ALTER TABLE animal
RENAME COLUMN data_nascimento TO data_nascimento;

-- 2. Adicionar Foreign Key entre animal e lote
ALTER TABLE animal
ADD CONSTRAINT fk_animal_lote
FOREIGN KEY (lote_id) REFERENCES lotes(id) ON DELETE CASCADE;

-- 3. Adicionar CHECK constraint para peso positivo
ALTER TABLE animal
ADD CONSTRAINT chk_peso_positivo
CHECK (peso > 0);

-- 4. Criar índice para melhorar performance de queries
CREATE INDEX idx_animal_lote_id ON animal(lote_id);

--rollback DROP INDEX idx_animal_lote_id;
--rollback ALTER TABLE animal DROP CONSTRAINT chk_peso_positivo;
--rollback ALTER TABLE animal DROP CONSTRAINT fk_animal_lote;
--rollback ALTER TABLE animal RENAME COLUMN data_nascimento TO data_nascimento;
