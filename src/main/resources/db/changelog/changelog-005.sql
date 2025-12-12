--liquibase formatted sql

--changeset vitor:5
ALTER TABLE animal
    ADD COLUMN peso DECIMAL(10,2) NOT NULL;

--rollback ALTER TABLE animal ADD COLUMN peso DECIMAL(10,2) NOT NULL;

