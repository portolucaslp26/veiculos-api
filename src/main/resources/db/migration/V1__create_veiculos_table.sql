CREATE TABLE veiculos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    descricao VARCHAR(255) NOT NULL,
    marca VARCHAR(50) NOT NULL,
    modelo VARCHAR(255) NOT NULL,
    opcionais TEXT,
    valor DECIMAL(19, 2) NOT NULL
);