--liquibase formatted sql

--changeset vitor:1
CREATE TABLE test_table
(
  test_id INT,
  test_column INT,
  PRIMARY KEY (test_id)
);

--rollback DROP TABLE test_table;