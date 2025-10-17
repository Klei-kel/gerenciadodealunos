
-- 1. Cria o banco de dados
CREATE DATABASE IF NOT EXISTS gerenciamento_alunos;
USE gerenciamento_alunos;
CREATE TABLE IF NOT EXISTS alunos (
    ra VARCHAR(10) PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    endereco VARCHAR(255),
    telefone VARCHAR(15),
    email VARCHAR(100),
    curso VARCHAR(50)
);
SELECT * FROM alunos;
