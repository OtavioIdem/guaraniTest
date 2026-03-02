-- Cria a tabela usuario caso ainda não exista
CREATE TABLE IF NOT EXISTS usuario (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    senha VARCHAR(255) NOT NULL,
    status BOOLEAN NOT NULL,
    tentativas_login INT NOT NULL,
    ultimo_login TIMESTAMP NOT NULL,
    data_criacao TIMESTAMP NOT NULL,
    data_atualizacao TIMESTAMP NOT NULL,
    perfil_id INT NOT NULL
);

-- Insere usuário manager com datas atuais
INSERT INTO usuario (nome, email, senha, status, tentativas_login, ultimo_login, data_criacao, data_atualizacao, perfil_id)
VALUES (
    'manager',
    'manager@gmail.com',
    'manager1234',
    TRUE,
    0,
    NOW(),
    NOW(),
    NOW(),
    1
)
ON CONFLICT (email) DO NOTHING;

INSERT INTO perfil(descricao, status)
VALUES('manager', TRUE)