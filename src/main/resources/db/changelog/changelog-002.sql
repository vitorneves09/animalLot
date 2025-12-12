--liquibase formatted sql

--changeset vitor:2
CREATE TABLE animal
(
  id SERIAL PRIMARY KEY,
  lote_id BIGINT NOT NULL,
  peso NUMERIC(10,2) NOT NULL,
  especie VARCHAR(100) NOT NULL,
  data_nascimento DATE,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

--rollback DROP TABLE animal;
