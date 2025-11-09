
CREATE DATABASE IF NOT EXISTS inova_saude_db;
USE inova_saude_db;

CREATE TABLE IF NOT EXISTS informacao_saude (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(255) NOT NULL,
    conteudo TEXT NOT NULL,
    topico VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS servico_local (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    endereco VARCHAR(500) NOT NULL,
    telefone VARCHAR(20),
    tipo_servico VARCHAR(100) NOT NULL 
);
