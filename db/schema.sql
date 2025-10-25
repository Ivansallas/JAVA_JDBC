-- Script de criação do banco e tabela para o projeto JAVA_JDBC
CREATE DATABASE IF NOT EXISTS ecommercejdbc CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE ecommercejdbc;

CREATE TABLE IF NOT EXISTS Produtos (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nome VARCHAR(255) NOT NULL,
  descricao TEXT,
  preco DECIMAL(10,2) NOT NULL,
  estoque INT NOT NULL
);
