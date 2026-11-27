-- Esquema inicial do projeto Fin.
-- O banco de dados deve existir antes da execução do Flyway.
-- Exemplo:
-- CREATE DATABASE controlefinanceiro
--     CHARACTER SET utf8mb4
--     COLLATE utf8mb4_unicode_ci;

-- Tabelas padrão usadas por JdbcUserDetailsManager/Spring Security.
CREATE TABLE users (
    username VARCHAR(50) NOT NULL,
    password VARCHAR(500) NOT NULL,
    enabled BOOLEAN NOT NULL,
    CONSTRAINT pk_users PRIMARY KEY (username)
) ENGINE = InnoDB
  DEFAULT CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_unicode_ci;

CREATE TABLE authorities (
    username VARCHAR(50) NOT NULL,
    authority VARCHAR(50) NOT NULL,
    CONSTRAINT pk_authorities PRIMARY KEY (username, authority),
    CONSTRAINT fk_authorities_users
        FOREIGN KEY (username)
        REFERENCES users (username)
        ON UPDATE CASCADE
        ON DELETE CASCADE
) ENGINE = InnoDB
  DEFAULT CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_unicode_ci;

-- Cadastro financeiro do usuário.
CREATE TABLE usuarios (
    id INT NOT NULL AUTO_INCREMENT,
    data_cadastro DATE NOT NULL,
    nome VARCHAR(150) NOT NULL,
    rg_cpf_cnpj VARCHAR(14) NOT NULL,
    usuario VARCHAR(50) NOT NULL,
    email VARCHAR(100) NOT NULL,
    data_desativacao DATE NULL,
    CONSTRAINT pk_usuarios PRIMARY KEY (id),
    CONSTRAINT uk_usuarios_documento UNIQUE (rg_cpf_cnpj),
    CONSTRAINT uk_usuarios_usuario UNIQUE (usuario),
    CONSTRAINT uk_usuarios_email UNIQUE (email)
) ENGINE = InnoDB
  DEFAULT CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_unicode_ci;

CREATE TABLE renda_fixa (
    id INT NOT NULL AUTO_INCREMENT,
    `user` INT NOT NULL,
    ativo VARCHAR(1) NOT NULL,
    data_inicial DATE NULL,
    data_final DATE NULL,
    receita_fixa DECIMAL(15, 2) NOT NULL,
    CONSTRAINT pk_renda_fixa PRIMARY KEY (id),
    CONSTRAINT fk_renda_fixa_usuario
        FOREIGN KEY (`user`)
        REFERENCES usuarios (id),
    CONSTRAINT ck_renda_fixa_ativo
        CHECK (ativo IN ('Y', 'N')),
    CONSTRAINT ck_renda_fixa_periodo
        CHECK (data_final IS NULL OR data_inicial IS NULL OR data_final >= data_inicial)
) ENGINE = InnoDB
  DEFAULT CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_unicode_ci;

CREATE INDEX ix_renda_fixa_usuario_ativo
    ON renda_fixa (`user`, ativo);

CREATE TABLE receitas_variaveis (
    id INT NOT NULL AUTO_INCREMENT,
    id_usuario INT NOT NULL,
    valor DECIMAL(15, 2) NOT NULL,
    descricao VARCHAR(254) NOT NULL,
    data_entrada DATE NOT NULL,
    CONSTRAINT pk_receitas_variaveis PRIMARY KEY (id),
    CONSTRAINT fk_receitas_variaveis_usuario
        FOREIGN KEY (id_usuario)
        REFERENCES usuarios (id)
) ENGINE = InnoDB
  DEFAULT CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_unicode_ci;

CREATE INDEX ix_receitas_variaveis_usuario_data
    ON receitas_variaveis (id_usuario, data_entrada);

CREATE TABLE gastos_fixos (
    id INT NOT NULL AUTO_INCREMENT,
    usuario INT NOT NULL,
    tipo_gasto VARCHAR(1) NOT NULL,
    ativo VARCHAR(1) NOT NULL,
    valor DECIMAL(15, 2) NOT NULL,
    local VARCHAR(50) NOT NULL,
    data_inicial DATE NOT NULL,
    data_final DATE NULL,
    CONSTRAINT pk_gastos_fixos PRIMARY KEY (id),
    CONSTRAINT fk_gastos_fixos_usuario
        FOREIGN KEY (usuario)
        REFERENCES usuarios (id),
    CONSTRAINT ck_gastos_fixos_tipo
        CHECK (tipo_gasto IN ('I', 'C')),
    CONSTRAINT ck_gastos_fixos_ativo
        CHECK (ativo IN ('S', 'N')),
    CONSTRAINT ck_gastos_fixos_periodo
        CHECK (data_final IS NULL OR data_inicial IS NULL OR data_final >= data_inicial)
) ENGINE = InnoDB
  DEFAULT CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_unicode_ci;

CREATE INDEX ix_gastos_fixos_usuario_ativo
    ON gastos_fixos (usuario, ativo);

CREATE TABLE ciclos_faturas (
    id INT NOT NULL AUTO_INCREMENT,
    id_usuario INT NOT NULL,
    dia_abertura INT NOT NULL,
    dia_vencimento INT NOT NULL,
    banco VARCHAR(1) NOT NULL,
    CONSTRAINT pk_ciclos_faturas PRIMARY KEY (id),
    CONSTRAINT fk_ciclos_faturas_usuario
        FOREIGN KEY (id_usuario)
        REFERENCES usuarios (id),
    CONSTRAINT ck_ciclos_faturas_dia_abertura
        CHECK (dia_abertura BETWEEN 1 AND 31),
    CONSTRAINT ck_ciclos_faturas_dia_vencimento
        CHECK (dia_vencimento BETWEEN 1 AND 31),
    CONSTRAINT ck_ciclos_faturas_banco
        CHECK (banco IN ('1', '2', '3'))
) ENGINE = InnoDB
  DEFAULT CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_unicode_ci;

CREATE INDEX ix_ciclos_faturas_usuario
    ON ciclos_faturas (id_usuario);

CREATE TABLE debitos (
    id INT NOT NULL AUTO_INCREMENT,
    id_ciclo INT NOT NULL,
    id_usuario INT NOT NULL,
    valor DECIMAL(15, 2) NOT NULL,
    tipo_compra VARCHAR(1) NOT NULL,
    nome_comprador VARCHAR(50) NOT NULL,
    tipo_pagamento VARCHAR(1) NOT NULL,
    numero_parcelas INT NULL,
    local_compra VARCHAR(100) NOT NULL,
    data_compra DATE NOT NULL,
    CONSTRAINT pk_debitos PRIMARY KEY (id),
    CONSTRAINT fk_debitos_ciclo
        FOREIGN KEY (id_ciclo)
        REFERENCES ciclos_faturas (id),
    CONSTRAINT fk_debitos_usuario
        FOREIGN KEY (id_usuario)
        REFERENCES usuarios (id),
    CONSTRAINT ck_debitos_tipo_compra
        CHECK (tipo_compra IN ('P', 'T')),
    CONSTRAINT ck_debitos_tipo_pagamento
        CHECK (tipo_pagamento IN ('D', 'C', 'P')),
    CONSTRAINT ck_debitos_numero_parcelas
        CHECK (numero_parcelas IS NULL OR numero_parcelas >= 1)
) ENGINE = InnoDB
  DEFAULT CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_unicode_ci;

CREATE INDEX ix_debitos_usuario_data
    ON debitos (id_usuario, data_compra);

CREATE INDEX ix_debitos_usuario_tipo_data
    ON debitos (id_usuario, tipo_compra, data_compra);

CREATE INDEX ix_debitos_ciclo
    ON debitos (id_ciclo);

CREATE TABLE contas (
    id INT NOT NULL AUTO_INCREMENT,
    ciclo INT NOT NULL,
    usuario INT NOT NULL,
    receita_fixa DECIMAL(15, 2) NULL,
    receita_variavel DECIMAL(15, 2) NULL,
    gasto_terceiros DECIMAL(15, 2) NULL,
    gasto_fixo DECIMAL(15, 2) NULL,
    gasto_variavel DECIMAL(15, 2) NULL,
    mes_fiscal INT NOT NULL,
    ano_fiscal INT NOT NULL,
    CONSTRAINT pk_contas PRIMARY KEY (id),
    CONSTRAINT fk_contas_ciclo
        FOREIGN KEY (ciclo)
        REFERENCES ciclos_faturas (id),
    CONSTRAINT fk_contas_usuario
        FOREIGN KEY (usuario)
        REFERENCES usuarios (id),
    CONSTRAINT ck_contas_mes_fiscal
        CHECK (mes_fiscal BETWEEN 1 AND 12),
    CONSTRAINT uk_contas_usuario_ciclo_periodo
        UNIQUE (usuario, ciclo, mes_fiscal, ano_fiscal)
) ENGINE = InnoDB
  DEFAULT CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_unicode_ci;

CREATE INDEX ix_contas_ciclo
    ON contas (ciclo);
