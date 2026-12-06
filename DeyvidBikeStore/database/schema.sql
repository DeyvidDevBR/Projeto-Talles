CREATE DATABASE IF NOT EXISTS deyvid_bike_store CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE deyvid_bike_store;
CREATE TABLE IF NOT EXISTS categorias (
 id BIGINT AUTO_INCREMENT PRIMARY KEY,
 nome VARCHAR(80) NOT NULL UNIQUE,
 descricao VARCHAR(255)
);
CREATE TABLE IF NOT EXISTS produtos (
 id BIGINT AUTO_INCREMENT PRIMARY KEY,
 nome VARCHAR(120) NOT NULL,
 descricao VARCHAR(255),
 preco DECIMAL(10,2) NOT NULL,
 quantidade INT NOT NULL DEFAULT 0,
 categoria_id BIGINT NOT NULL,
 CONSTRAINT fk_produto_categoria FOREIGN KEY (categoria_id) REFERENCES categorias(id)
   ON UPDATE CASCADE ON DELETE RESTRICT,
 CONSTRAINT chk_produto_preco CHECK (preco >= 0),
 CONSTRAINT chk_produto_quantidade CHECK (quantidade >= 0)
);
INSERT IGNORE INTO categorias (nome, descricao) VALUES
('Bicicletas','Bicicletas completas para diferentes modalidades'),
('Componentes','Pecas e componentes para bicicletas'),
('Acessorios','Acessorios para ciclistas');
