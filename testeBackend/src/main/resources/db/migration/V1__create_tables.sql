-- =============================
-- Tabela categoria
-- =============================
CREATE TABLE categoria (
    id BIGSERIAL PRIMARY KEY,
    descricao VARCHAR(150) NOT NULL
);

-- =============================
-- Tabela perfil
-- =============================
CREATE TABLE perfil (
    id BIGSERIAL PRIMARY KEY,
    descricao VARCHAR(255) NOT NULL,
    status BOOLEAN NOT NULL DEFAULT TRUE
);

-- =============================
-- Tabela usuarios
-- =============================
CREATE TABLE usuarios (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    senha VARCHAR(255) NOT NULL,
    status BOOLEAN NOT NULL DEFAULT TRUE,
    tentativas_login INT NOT NULL DEFAULT 0,
    ultimo_login TIMESTAMP,
    data_criacao TIMESTAMP NOT NULL,
    data_atualizacao TIMESTAMP
);

-- Tabela de join usuarios_perfis
CREATE TABLE usuarios_perfis (
    usuario_id INT NOT NULL,
    perfil_id BIGINT NOT NULL,
    PRIMARY KEY (usuario_id, perfil_id),
    CONSTRAINT fk_usuario FOREIGN KEY (usuario_id) REFERENCES usuarios(id),
    CONSTRAINT fk_perfil FOREIGN KEY (perfil_id) REFERENCES perfil(id)
);

-- =============================
-- Tabela produto
-- =============================
CREATE TABLE produto (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    descricao TEXT NOT NULL,
    preco NUMERIC(15,2) NOT NULL,
    status BOOLEAN NOT NULL DEFAULT TRUE,
    data_cadastro TIMESTAMP NOT NULL
);

-- Tabela de join produtos_categorias
CREATE TABLE produtos_categorias (
    produto_id BIGINT NOT NULL,
    categoria_id BIGINT NOT NULL,
    PRIMARY KEY (produto_id, categoria_id),
    CONSTRAINT fk_produto_categoria FOREIGN KEY (produto_id) REFERENCES produto(id),
    CONSTRAINT fk_categoria_produto FOREIGN KEY (categoria_id) REFERENCES categoria(id)
);

-- Tabela pedido
-- =============================
CREATE TABLE pedido (
    id BIGSERIAL PRIMARY KEY,
    numero_pedido BIGINT NOT NULL UNIQUE,
    data_pedido TIMESTAMP NOT NULL,
    status VARCHAR(50) NOT NULL,
    valor_total NUMERIC(15,2) NOT NULL,
    valor_frete NUMERIC(15,2) NOT NULL,
    desconto NUMERIC(15,2) NOT NULL,
    observacoes VARCHAR(500),
    usuario_id INT NOT NULL,
    CONSTRAINT fk_usuario_pedido FOREIGN KEY (usuario_id) REFERENCES usuarios(id)
);

-- Tabela de join produtos_pedidos (se for necessário, pelo seu ProdutoEntity)
CREATE TABLE produtos_pedidos (
    produto_id BIGINT NOT NULL,
    pedido_id BIGINT NOT NULL,
    PRIMARY KEY (produto_id, pedido_id),
    CONSTRAINT fk_produto_pedido FOREIGN KEY (produto_id) REFERENCES produto(id),
    CONSTRAINT fk_pedido_produto FOREIGN KEY (pedido_id) REFERENCES pedido(id)
);

-- =============================
-- Tabela item_pedido
-- =============================
CREATE TABLE item_pedido (
    id BIGSERIAL PRIMARY KEY,
    quantidade INT NOT NULL,
    preco_unitario NUMERIC(15,2) NOT NULL,
    sub_total NUMERIC(15,2) NOT NULL,
    produto_id BIGINT NOT NULL,
    pedido_id BIGINT NOT NULL,
    CONSTRAINT fk_item_produto FOREIGN KEY (produto_id) REFERENCES produto(id),
    CONSTRAINT fk_item_pedido FOREIGN KEY (pedido_id) REFERENCES pedido(id)
);

-- =============================
-- Tabela pagamento
-- =============================
CREATE TABLE pagamento (
    id BIGSERIAL PRIMARY KEY,
    descricao VARCHAR(100),
    status_pagamento VARCHAR(100) NOT NULL,
    valor NUMERIC(15,2) NOT NULL,
    data_pagamento TIMESTAMP NOT NULL,
    codigo_transacao VARCHAR(255) UNIQUE,
    pedido_id BIGINT NOT NULL UNIQUE,
    CONSTRAINT fk_pagamento_pedido FOREIGN KEY (pedido_id) REFERENCES pedido(id)
);