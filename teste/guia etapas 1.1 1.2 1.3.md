# Guia prático — etapas 1.1, 1.2 e 1.3

Este arquivo explica como executar as três primeiras subetapas do tópico 1 do `fluxo de trabalho.md`:

1. documentar os requisitos do ambiente;
2. separar a configuração local das configurações versionadas;
3. definir a criação do banco e das tabelas.

Os exemplos abaixo são um roteiro. Primeiro entenda e valide cada decisão; depois aplique as mudanças nos arquivos reais do projeto.

---

## 1.1. Documentar os requisitos do ambiente

### Objetivo

Permitir que outra pessoa saiba exatamente quais programas instalar, quais versões usar e como confirmar se o ambiente está correto.

### Passo 1 — confirmar o Java definido no projeto

Abra o `pom.xml` e localize:

```xml
<properties>
    <java.version>21</java.version>
</properties>
```

Isso significa que Java 21 é a versão oficial do projeto. Não é necessário alterar esse trecho neste momento.

No terminal, confirme as instalações:

```powershell
java -version
javac -version
```

Os dois comandos devem informar a versão 21. O comando `javac` é importante porque confirma a presença do JDK completo, necessário para compilar o projeto.

Se `java` e `javac` mostrarem versões diferentes, corrija `JAVA_HOME` e a variável `Path` antes de continuar.

Exemplo esperado:

```text
java version "21..."
javac 21...
```

### Passo 2 — conferir o Maven

Enquanto o Maven Wrapper não for restaurado na etapa 1.4, confira o Maven instalado globalmente:

```powershell
mvn -version
```

Confirme no resultado:

- uma versão do Maven compatível com Java 21;
- `Java version: 21`;
- o caminho correto do Java.

Depois da etapa 1.4, o comando oficial do projeto deverá ser:

```powershell
./mvnw.cmd -version
```

No Prompt de Comando também pode ser usado:

```bat
mvnw.cmd -version
```

### Passo 3 — conferir o MySQL

Execute:

```powershell
mysql --version
```

Se o comando não for reconhecido, o MySQL pode estar instalado sem o diretório `bin` no `Path`. Isso não impede o uso por uma interface gráfica, mas o terminal facilita a preparação e a validação do banco.

Confirme também que o serviço do MySQL está iniciado e ouvindo na porta definida pela URL JDBC. No projeto atual, uma URL como esta usa a porta padrão 3306:

```properties
spring.datasource.url=jdbc:mysql://localhost/controlefinanceiro
```

Uma forma mais explícita seria:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/controlefinanceiro
```

### Passo 4 — criar ou atualizar o README

Crie um `README.md` na raiz, caso ele ainda não exista. Um conteúdo inicial pode ser:

````markdown
# Fin

Aplicação web para controle financeiro pessoal.

## Requisitos

- JDK 21
- MySQL Server
- Git
- Maven Wrapper incluído no projeto

## Verificação do ambiente

No Windows:

```powershell
java -version
javac -version
mysql --version
./mvnw.cmd -version
```

Todos os comandos de Java devem indicar a versão 21.

## Portas padrão

- aplicação: 8080
- MySQL: 3306

## Codificação

O código-fonte, os templates e o banco devem usar UTF-8. O banco deve usar
`utf8mb4`.
````

### Passo 5 — conferir a codificação

O projeto contém sinais de texto interpretado com a codificação errada, como `FunÃ§Ã£o`. Para evitar novos casos:

- mantenha os arquivos Java, HTML, CSS e Markdown em UTF-8;
- configure o editor para UTF-8;
- use `<meta charset="UTF-8">` nas páginas HTML;
- crie o banco e as tabelas com `utf8mb4`;
- não converta arquivos para ANSI ou Windows-1252.

No VS Code, a codificação aparece na barra inferior. Ao salvar, escolha `Save with Encoding` e depois `UTF-8`, se necessário.

### Validação da etapa 1.1

- [ ] `java -version` retorna Java 21.
- [ ] `javac -version` retorna Java 21.
- [ ] `mvn -version` funciona enquanto o Wrapper não estiver pronto.
- [ ] `mysql --version` funciona ou o caminho alternativo está documentado.
- [ ] O `README.md` registra requisitos, comandos, portas e codificação.

---

## 1.2. Separar configuração local e configuração versionada

### Objetivo

Evitar senhas no Git e permitir que cada ambiente forneça suas próprias credenciais sem editar o código.

### Estrutura recomendada

Use três níveis:

1. `application.properties`: configuração comum e referências a variáveis de ambiente;
2. `application-example.properties`: exemplo explicativo sem segredos;
3. variáveis de ambiente: valores reais usados na máquina.

Não crie um segundo arquivo real com senha dentro do repositório.

### Passo 1 — alterar `application.properties`

O arquivo real pode ficar assim:

```properties
spring.application.name=fin

spring.datasource.url=${DB_URL:jdbc:mysql://localhost:3306/controlefinanceiro}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

spring.mvc.format.date=iso
spring.mvc.problemdetails.enabled=true

logging.level.root=WARN
logging.level.org.springframework=WARN
logging.level.com.douglas=DEBUG

server.error.include-stacktrace=on-param
```

Como funciona:

- `${DB_URL:valor}` usa `DB_URL` quando ela existir; caso contrário, usa o valor depois de `:`;
- `${DB_USERNAME}` exige a variável `DB_USERNAME`;
- `${DB_PASSWORD}` exige a variável `DB_PASSWORD`.

Durante a etapa 1.3, `ddl-auto=update` ainda pode ser mantido temporariamente. Depois que as migrations estiverem prontas, troque por:

```properties
spring.jpa.hibernate.ddl-auto=validate
```

### Passo 2 — criar o arquivo de exemplo

Crie `src/main/resources/application-example.properties`:

```properties
# Exemplo de configuração. Não coloque credenciais reais neste arquivo.

spring.application.name=fin

spring.datasource.url=${DB_URL:jdbc:mysql://localhost:3306/controlefinanceiro}
spring.datasource.username=${DB_USERNAME:usuario_local}
spring.datasource.password=${DB_PASSWORD:troque_este_valor}

spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
spring.jpa.hibernate.ddl-auto=validate
spring.mvc.format.date=iso
```

Esse arquivo serve apenas como documentação. O Spring Boot continuará lendo `application.properties`.

### Passo 3 — definir as variáveis no Windows

Para a sessão atual do PowerShell:

```powershell
$env:DB_URL = "jdbc:mysql://localhost:3306/controlefinanceiro"
$env:DB_USERNAME = "fin_app"
$env:DB_PASSWORD = "sua_senha_local"
```

Esses valores desaparecem quando o terminal é fechado, o que é útil para testes.

Para executar a aplicação na mesma sessão:

```powershell
./mvnw.cmd spring-boot:run
```

Enquanto o Wrapper não estiver pronto:

```powershell
mvn spring-boot:run
```

Não escreva a senha real em documentação, capturas de tela, logs ou commits.

### Passo 4 — configurar pela IDE

No VS Code, as variáveis podem ser incluídas temporariamente na configuração de execução. Porém, um arquivo versionado como `.vscode/launch.json` não deve conter a senha real.

Use valores de ambiente definidos no sistema ou um arquivo local ignorado pelo Git. Se optar por um arquivo `.env`, confirme primeiro que a ferramenta usada para iniciar o Spring realmente carrega esse arquivo; o Spring Boot não lê `.env` automaticamente em todas as formas de execução.

### Passo 5 — revisar `.gitignore`

Exemplo de entradas locais:

```gitignore
/target/

# Configurações locais e segredos
.env
.env.*
!.env.example
src/main/resources/application-local.properties
```

Não ignore `application.properties` se ele contiver apenas referências às variáveis. Também não ignore `application-example.properties`, pois ele deve ser versionado.

### Passo 6 — revisar credenciais já existentes

Procure por propriedades sensíveis:

```powershell
rg -n -i "password|passwd|secret|token|api.?key|datasource.username" .
```

Revise os resultados sem compartilhar seu conteúdo. Verifique também o `src.rar`, pois ele pode conter uma versão antiga de `application.properties`.

Se uma senha real já tiver sido commitada, apenas removê-la do arquivo atual não é suficiente: troque a senha no MySQL. A limpeza do histórico Git pode ser avaliada separadamente, porque reescrever histórico afeta outros clones.

### Validação da etapa 1.2

- [ ] O `application.properties` não contém senha real.
- [ ] O arquivo de exemplo foi criado e pode ser versionado.
- [ ] `.gitignore` cobre arquivos locais escolhidos.
- [ ] A aplicação recebe usuário e senha por variáveis de ambiente.
- [ ] A aplicação conecta ao banco após definir as variáveis.
- [ ] Qualquer senha anteriormente exposta foi substituída no MySQL.

---

## 1.3. Definir a criação do banco e das tabelas

### Decisão recomendada

Use Flyway para versionar o banco. Ele executa scripts SQL numerados na ordem e registra quais versões já foram aplicadas.

Para este projeto, isso é mais seguro que depender permanentemente de:

```properties
spring.jpa.hibernate.ddl-auto=update
```

O `update` é útil durante protótipos, mas pode modificar o banco de maneiras difíceis de revisar e não substitui um histórico de mudanças.

### Passo 1 — adicionar o Flyway

No `pom.xml`, dentro de `<dependencies>`, adicione:

```xml
<dependency>
    <groupId>org.flywaydb</groupId>
    <artifactId>flyway-core</artifactId>
</dependency>

<dependency>
    <groupId>org.flywaydb</groupId>
    <artifactId>flyway-mysql</artifactId>
</dependency>
```

Não fixe versões manualmente quando o parent estável do Spring Boot puder gerenciá-las. Por isso, o alinhamento do `pom.xml` da etapa 1.5 deve ser considerado antes da aplicação definitiva desta mudança.

### Passo 2 — criar o usuário e o banco no MySQL

Entre no MySQL com uma conta administrativa e execute um script semelhante a este, trocando a senha local:

```sql
CREATE DATABASE IF NOT EXISTS controlefinanceiro
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

CREATE USER IF NOT EXISTS 'fin_app'@'localhost'
    IDENTIFIED BY 'troque_por_uma_senha_local';

GRANT SELECT, INSERT, UPDATE, DELETE, CREATE, ALTER, INDEX,
      REFERENCES, DROP
ON controlefinanceiro.* TO 'fin_app'@'localhost';

FLUSH PRIVILEGES;
```

Não coloque esse script com uma senha real no Git. Se ele for versionado como exemplo, use um marcador claro no lugar da senha.

### Passo 3 — criar a pasta de migrations

Crie:

```text
src/main/resources/db/migration/
```

O primeiro arquivo pode ser:

```text
V1__create_security_tables.sql
```

Conteúdo de exemplo:

```sql
CREATE TABLE users (
    username VARCHAR(50) NOT NULL,
    password VARCHAR(500) NOT NULL,
    enabled BOOLEAN NOT NULL,
    CONSTRAINT pk_users PRIMARY KEY (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE authorities (
    username VARCHAR(50) NOT NULL,
    authority VARCHAR(50) NOT NULL,
    CONSTRAINT fk_authorities_users
        FOREIGN KEY (username) REFERENCES users (username)
        ON DELETE CASCADE,
    CONSTRAINT uk_authorities_username_authority
        UNIQUE (username, authority)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
```

Depois de criar essa migration, remova o SQL equivalente que está apenas comentado em `SecurityConfig.java`.

### Passo 4 — criar as tabelas do domínio

Crie outro arquivo:

```text
V2__create_financial_tables.sql
```

Antes de escrever o SQL definitivo, monte uma tabela de correspondência:

| Entidade Java | Tabela | Chave principal | Ligações principais |
|---|---|---|---|
| `UserModel` | `usuarios` | `id` | possui rendas e lançamentos |
| `FixedIncomeModel` | `renda_fixa` | `id` | usuário |
| `VariableIncomeModel` | `receitas_variaveis` | `id` | usuário |
| `FixedExpensesModel` | `gastos_fixos` | `id` | usuário |
| `InvoiceCycleModel` | `ciclos_faturas` | `id` | usuário |
| `DebitModel` | `debitos` | `id` | usuário e ciclo |
| `BillModel` | `contas` | `id` | usuário e ciclo |

Para cada campo, compare quatro informações:

1. nome da coluna em `@Column` ou `@JoinColumn`;
2. tipo Java;
3. tipo SQL;
4. possibilidade de valor nulo.

Mapeamentos recomendados:

| Tipo Java | Tipo MySQL sugerido |
|---|---|
| `Integer` para ID | `INT` |
| `String` curta | `VARCHAR(tamanho)` |
| `LocalDate` | `DATE` |
| `BigDecimal` monetário | `DECIMAL(15,2)` |
| enum convertido para uma letra | `CHAR(1)` |

Exemplo parcial de uma tabela do domínio:

```sql
CREATE TABLE usuarios (
    id INT NOT NULL AUTO_INCREMENT,
    data_cadastro DATE NOT NULL,
    nome VARCHAR(150) NOT NULL,
    rg_cpf_cnpj VARCHAR(20),
    usuario VARCHAR(50) NOT NULL,
    email VARCHAR(254) NOT NULL,
    data_desativacao DATETIME NULL,
    CONSTRAINT pk_usuarios PRIMARY KEY (id),
    CONSTRAINT uk_usuarios_usuario UNIQUE (usuario),
    CONSTRAINT uk_usuarios_email UNIQUE (email)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
```

Exemplo parcial de uma tabela dependente:

```sql
CREATE TABLE receitas_variaveis (
    id INT NOT NULL AUTO_INCREMENT,
    id_usuario INT NOT NULL,
    valor DECIMAL(15,2) NOT NULL,
    descricao VARCHAR(255) NOT NULL,
    data_entrada DATE NOT NULL,
    CONSTRAINT pk_receitas_variaveis PRIMARY KEY (id),
    CONSTRAINT fk_receitas_variaveis_usuario
        FOREIGN KEY (id_usuario) REFERENCES usuarios (id),
    INDEX ix_receitas_variaveis_usuario_data
        (id_usuario, data_entrada)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
```

Não copie esses exemplos como migration completa sem antes comparar todos os Models. Alguns nomes atuais são diferentes entre as entidades, como `usuario`, `user` e `id_usuario`. A migration e os Models precisam usar exatamente o mesmo contrato.

### Passo 5 — decidir restrições importantes

Inclua restrições no banco para regras que nunca podem ser violadas:

- login único;
- email único, se essa for a regra do produto;
- valores obrigatórios com `NOT NULL`;
- chaves estrangeiras para usuário e ciclo;
- índices em consultas por usuário e data;
- uma fatura por usuário, ciclo, mês fiscal e ano fiscal.

Exemplo da última restrição, depois de confirmar os nomes reais das colunas:

```sql
CONSTRAINT uk_contas_periodo
    UNIQUE (usuario, ciclo, fiscal_month, fiscal_year)
```

### Passo 6 — configurar a validação do Hibernate

Quando todas as migrations estiverem corretas, use:

```properties
spring.jpa.hibernate.ddl-auto=validate
```

Na inicialização:

1. o Flyway cria ou atualiza o esquema;
2. o Hibernate compara as entidades com o banco;
3. a aplicação falha claramente se houver divergência.

### Passo 7 — testar a partir de um banco vazio

Faça esta validação somente em um banco descartável de desenvolvimento ou teste:

1. crie um banco vazio;
2. aponte `DB_URL` para ele;
3. inicie a aplicação;
4. verifique a tabela `flyway_schema_history`;
5. confira se V1 e V2 foram aplicadas;
6. confirme que o Hibernate validou as entidades;
7. execute cadastro e login quando esses fluxos forem corrigidos.

Nunca apague ou recrie o banco que contém dados importantes para fazer esse teste.

### Validação da etapa 1.3

- [ ] Flyway foi adicionado ao projeto.
- [ ] O banco usa `utf8mb4`.
- [ ] As tabelas de autenticação são criadas por migration.
- [ ] Todas as entidades possuem tabelas e colunas correspondentes.
- [ ] Valores monetários usam `DECIMAL`.
- [ ] Chaves estrangeiras, índices e unicidades foram definidos.
- [ ] `ddl-auto` foi alterado para `validate` após a conclusão das migrations.
- [ ] Um banco vazio pode ser preparado automaticamente.

---

## Ordem prática entre as três etapas

Execute nesta sequência:

1. confirme Java, Maven e MySQL;
2. registre os requisitos no `README.md`;
3. retire as credenciais reais do `application.properties` e configure variáveis de ambiente;
4. teste a conexão usando essas variáveis;
5. alinhe as versões do `pom.xml` conforme a etapa 1.5 do fluxo;
6. adicione Flyway;
7. crie primeiro a migration de autenticação;
8. compare todos os Models antes de criar a migration financeira;
9. valide tudo em um banco vazio e descartável;
10. troque `ddl-auto=update` por `ddl-auto=validate`.

## Resultado esperado

Ao terminar:

- os requisitos estarão documentados;
- nenhuma senha real precisará ficar no repositório;
- o banco poderá ser criado a partir de migrations versionadas;
- divergências entre Models e tabelas aparecerão na inicialização;
- outra pessoa poderá preparar o ambiente seguindo instruções explícitas.
