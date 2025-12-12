--liquibase formatted sql

--changeset vitor:4
ALTER TABLE lotes ALTER COLUMN quantidade DROP NOT NULL;
ALTER TABLE lotes ALTER COLUMN peso_medio DROP NOT NULL;

--rollback ALTER TABLE lotes ALTER COLUMN quantidade SET NOT NULL;
--rollback ALTER TABLE lotes ALTER COLUMN peso_medio SET NOT NULL;