# Fin

Aplicação web para controle financeiro pessoal. O projeto permite organizar usuários, renda fixa, receitas variáveis, gastos fixos, débitos, ciclos de fatura e o resumo financeiro de cada período.

## Tecnologias

- Java 21
- Spring Boot
- Spring MVC
- Spring Security
- Spring Data JPA
- Thymeleaf
- MySQL
- Maven Wrapper

## Requisitos

Antes de iniciar, instale:

- JDK 21;
- MySQL Server;
- Git.

Não é necessário instalar o Maven globalmente, pois o projeto contém o Maven Wrapper.

Confira o ambiente no PowerShell:

```powershell
java -version
javac -version
mysql --version
./mvnw.cmd -version
```

`java` e `javac` devem indicar a versão 21.

## Banco de dados

Por padrão, a aplicação espera um banco MySQL chamado `controlefinanceiro` na porta `3306`.

Entre no MySQL com uma conta administrativa e crie o banco:

```sql
CREATE DATABASE IF NOT EXISTS controlefinanceiro
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;
```

Enquanto o projeto ainda não possui migrations completas, o Hibernate usa as entidades JPA para atualizar as tabelas do domínio por meio de `spring.jpa.hibernate.ddl-auto=update`.

O Spring Security também precisa destas tabelas:

```sql
USE controlefinanceiro;

CREATE TABLE IF NOT EXISTS users (
    username VARCHAR(50) NOT NULL,
    password VARCHAR(500) NOT NULL,
    enabled BOOLEAN NOT NULL,
    CONSTRAINT pk_users PRIMARY KEY (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS authorities (
    username VARCHAR(50) NOT NULL,
    authority VARCHAR(50) NOT NULL,
    CONSTRAINT fk_authorities_users
        FOREIGN KEY (username) REFERENCES users (username)
        ON DELETE CASCADE,
    CONSTRAINT uk_authorities_username_authority
        UNIQUE (username, authority)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
```

Esses comandos são provisórios. O fluxo de trabalho do projeto prevê transferir toda a criação do esquema para migrations versionadas.

## Configuração da conexão

Configure `src/main/resources/application.properties` sem publicar credenciais reais.

A configuração recomendada é:

```properties
spring.datasource.url=${DB_URL:jdbc:mysql://localhost:3306/controlefinanceiro}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
```

No PowerShell, defina as variáveis para a sessão atual:

```powershell
$env:DB_URL = "jdbc:mysql://localhost:3306/controlefinanceiro"
$env:DB_USERNAME = "seu_usuario_mysql"
$env:DB_PASSWORD = "sua_senha_mysql"
```

Essas variáveis deixam de existir quando o terminal é fechado. Não coloque a senha real no README, no Git ou em arquivos compartilhados.

## Compilação

Na raiz do projeto, execute:

```powershell
./mvnw.cmd clean compile
```

O Maven Wrapper baixa e utiliza a versão do Maven definida em `.mvn/wrapper/maven-wrapper.properties`.

## Executando pela IDE

Abra e execute a classe:

```text
src/main/java/com/douglas/FinApplication.java
```

No VS Code, use a configuração `FinApplication` ou a opção **Run Java** sobre o método `main`.

A IDE deve receber as mesmas variáveis `DB_URL`, `DB_USERNAME` e `DB_PASSWORD`. Se ela tiver sido aberta antes de essas variáveis serem definidas no sistema, reinicie a IDE.

## Executando pelo Maven Wrapper

No PowerShell:

```powershell
./mvnw.cmd spring-boot:run
```

O terminal ficará ocupado enquanto a aplicação estiver em execução. Para encerrá-la, pressione `Ctrl+C`.

## Acesso local

Com a aplicação iniciada, acesse:

```text
http://localhost:8080/home/login
```

O cadastro de um novo usuário está disponível em:

```text
http://localhost:8080/cadastro
```

## Testes

Execute:

```powershell
./mvnw.cmd test
```

O ambiente de testes ainda precisa ser isolado do banco de desenvolvimento. Antes de ampliar os testes, crie um profile `test` com banco próprio, conforme descrito no fluxo de trabalho.

## Comandos úteis

| Comando | Finalidade |
|---|---|
| `./mvnw.cmd -version` | Mostra as versões do Maven e do Java usadas pelo Wrapper |
| `./mvnw.cmd clean` | Remove os arquivos gerados em `target` |
| `./mvnw.cmd compile` | Compila o código principal |
| `./mvnw.cmd test` | Executa os testes |
| `./mvnw.cmd package` | Gera o arquivo JAR em `target` |
| `./mvnw.cmd spring-boot:run` | Compila e inicia a aplicação |

Em Linux ou macOS, substitua `./mvnw.cmd` por `./mvnw`.

## Estrutura principal

```text
src/main/java/com/douglas/
├── config/       configurações do Spring e da segurança
├── controller/   rotas e preparação das páginas
├── DTO/          objetos recebidos pelos formulários
├── enums/        tipos usados pelo domínio
├── manager/      acesso ao usuário autenticado
├── model/        entidades JPA
├── repository/   acesso ao banco de dados
├── service/      regras da aplicação
└── utils/        utilitários, incluindo cálculos de datas

src/main/resources/
├── static/       CSS e JavaScript
├── templates/    páginas Thymeleaf
└── application.properties
```

## Problemas comuns

### `java` ou `javac` não está na versão 21

Confira `JAVA_HOME` e a ordem dos diretórios na variável `Path`. Depois abra um novo terminal.

### Falha ao conectar ao MySQL

Confira:

- se o serviço MySQL está iniciado;
- se o banco `controlefinanceiro` existe;
- se a porta da URL JDBC está correta;
- se `DB_USERNAME` e `DB_PASSWORD` foram definidos;
- se o usuário possui permissão sobre o banco.

### Porta 8080 ocupada

Encerre o processo que usa a porta ou defina temporariamente outra porta:

```powershell
$env:SERVER_PORT = "8081"
./mvnw.cmd spring-boot:run
```

Nesse caso, acesse `http://localhost:8081/home/login`.

### Wrapper não inicia

Confirme se estes arquivos existem:

```text
.mvn/wrapper/maven-wrapper.properties
mvnw
mvnw.cmd
```

Depois execute:

```powershell
./mvnw.cmd -version
```

## Planejamento

O planejamento da versão básica está em [teste/fluxo de trabalho.md](teste/fluxo%20de%20trabalho.md). As instruções detalhadas das três primeiras etapas estão em [teste/guia etapas 1.1 1.2 1.3.md](teste/guia%20etapas%201.1%201.2%201.3.md).

O próximo objetivo técnico é tornar a execução reproduzível, retirar credenciais da configuração versionada e criar migrations para o banco antes de avançar nas regras financeiras.
