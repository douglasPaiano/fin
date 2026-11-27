# Fluxo de trabalho — versão básica do controle financeiro

Objetivo: permitir que um usuário se cadastre, configure seus ciclos, registre receitas e despesas e consulte um saldo correto por período, preservando o histórico.

Use os itens como checklist. Execute as etapas na ordem abaixo; cada critério de conclusão indica quando avançar. O diagnóstico inicial foi baseado na leitura do projeto e na compilação, sem validação da aplicação contra o MySQL.

## 1. Preparar uma execução reproduzível

Esta etapa deve ser feita antes das alterações nas regras financeiras. Ela cria uma base conhecida para que erros de ambiente não sejam confundidos com erros do código.

### 1.1. Documentar os requisitos do ambiente

- [] 
- [x] Registrar no `README.md` os programas necessários:
  - [] JDK 21, e não apenas o JRE.
  - [] MySQL Server.
  - [] Git para obter e versionar o projeto.
  - [] Maven apenas como alternativa, pois o Maven Wrapper deverá ser o comando principal.
- [x] Informar como verificar cada instalação:
  - [] `java -version` deve indicar Java 21.
  - [] `javac -version` deve indicar Java 21.
  - [] `mysql --version` deve reconhecer o cliente do MySQL.
  - [] `mvnw.cmd -version` no Windows ou `./mvnw -version` em Linux/macOS deve funcionar.
- [] Registrar a porta padrão da aplicação e a porta esperada do MySQL.
- [] Informar a codificação UTF-8 para evitar textos como `FunÃ§Ã£o` nas páginas.
- [] Informar o sistema operacional usado no desenvolvimento e observar diferenças entre `mvnw.cmd` e `./mvnw`.

**Arquivos envolvidos:** `pom.xml`, `README.md`, `.mvn/wrapper/maven-wrapper.properties`.

**Critério de aceite:** uma pessoa que ainda não conhece o projeto consegue identificar tudo o que precisa instalar e confirmar as versões usando apenas o `README.md`.

### 1.2. Separar a configuração local das configurações versionadas

- [] Criar `src/main/resources/application-example.properties` com valores de exemplo e sem senha real.
- [] Manter no arquivo de exemplo as propriedades necessárias para iniciar o projeto:
  - [] nome da aplicação;
  - [] URL JDBC;
  - [] usuário do banco;
  - [] senha indicada por marcador, por exemplo `${DB_PASSWORD}`;
  - [] dialect do MySQL;
  - [] estratégia de criação/validação do esquema;
  - [] configurações de data e logs realmente necessárias.
- [] Fazer `application.properties` obter dados sensíveis por variáveis de ambiente, por exemplo:
  - [] `DB_URL`;
  - [] `DB_USERNAME`;
  - [] `DB_PASSWORD`.
- [] Definir valores locais seguros apenas para propriedades que não sejam secretas.
- [] Conferir se `.gitignore` impede o versionamento de arquivos locais com credenciais.
- [] Documentar no `README.md` como criar ou configurar o arquivo local.
- [] Verificar no histórico e nos arquivos compactados se alguma credencial real foi armazenada; se tiver sido, removê-la do uso atual e trocar a senha no MySQL.

**Arquivos envolvidos:** `src/main/resources/application.properties`, novo `application-example.properties`, `.gitignore`, `README.md` e `src.rar` apenas para inspeção de segurança.

**Critério de aceite:** o repositório contém tudo o que é necessário para entender a configuração, mas não expõe usuário privilegiado, senha real ou outro segredo.

### 1.3. Definir a criação do banco e das tabelas

- [] Criar uma pasta para os scripts, por exemplo `src/main/resources/db/migration`.
- [] Escolher uma estratégia única para o esquema:
  - [] preferencialmente migrations versionadas com Flyway;
  - [] temporariamente, um script SQL versionado e executado manualmente.
- [] Criar o banco `controlefinanceiro` com codificação `utf8mb4`.
- [] Versionar a criação das tabelas usadas pelo Spring Security:
  - [] `users`;
  - [] `authorities`;
  - [] chave estrangeira de `authorities` para `users`;
  - [] índice único de usuário e autoridade.
- [] Versionar as tabelas do domínio:
  - [] `usuarios`;
  - [] `renda_fixa`;
  - [] `receitas_variaveis`;
  - [] `gastos_fixos`;
  - [] `ciclos_faturas`;
  - [] `debitos`;
  - [] `contas`.
- [] Comparar nomes, tipos, nulabilidade e chaves estrangeiras do SQL com as anotações JPA dos Models.
- [] Definir precisão e escala para valores monetários, evitando tipos imprecisos.
- [] Criar índices para as buscas frequentes por usuário, ciclo e período fiscal.
- [] Definir restrições que impeçam duplicidades importantes, especialmente uma conta por usuário, ciclo, mês e ano.
- [] Depois que o esquema estiver versionado, substituir `spring.jpa.hibernate.ddl-auto=update` por `validate` nos ambientes normais.
- [] Remover os comandos SQL comentados de `SecurityConfig` após transferi-los para a migration ou script oficial.

**Arquivos envolvidos:** Models em `src/main/java/com/douglas/model`, `SecurityConfig.java`, `application.properties`, `pom.xml` e os novos scripts/migrations.

**Critério de aceite:** um banco vazio pode ser preparado de forma previsível, e a aplicação valida o esquema sem depender de alterações automáticas e silenciosas do Hibernate.

### 1.4. Restaurar e validar o Maven Wrapper

- [] Criar a pasta `.mvn/wrapper`, caso não exista.
- [] Gerar ou restaurar `.mvn/wrapper/maven-wrapper.properties`.
- [] Fixar uma versão estável do Maven compatível com Java 21.
- [] Manter `mvnw` e `mvnw.cmd` versionados e executáveis nos respectivos sistemas.
- [] Definir `distributionUrl` para a distribuição oficial do Maven.
- [] Adicionar o checksum da distribuição, se a versão do Wrapper utilizada oferecer esse mecanismo.
- [] Testar no Windows com `mvnw.cmd -version`.
- [] Testar a compilação com `mvnw.cmd clean compile`.
- [] Testar os testes automatizados com `mvnw.cmd test` quando o banco de testes estiver configurado.
- [] Atualizar o `README.md` para usar o Wrapper em todos os exemplos de comando.

**Arquivos envolvidos:** `.mvn/wrapper/maven-wrapper.properties`, `mvnw`, `mvnw.cmd`, `.gitignore`, `README.md`.

**Critério de aceite:** o projeto compila em uma máquina sem Maven instalado globalmente, usando somente o JDK e o Maven Wrapper.

### 1.5. Alinhar as dependências do Spring Boot

- [] Substituir `spring-boot-starter-parent` na versão `3.3.2-SNAPSHOT` por uma versão estável definida para o projeto.
- [] Remover versões explícitas dos starters gerenciados pelo parent, incluindo Web, Thymeleaf, Security, Logging e Test.
- [] Remover dependências redundantes:
  - [] avaliar se `spring-boot-starter-jdbc` é necessário além de Data JPA;
  - [] remover a declaração direta de `logback-classic` se o starter padrão já o fornece;
  - [] não declarar `spring-boot-starter-logging` separadamente sem uma necessidade específica.
- [] Atualizar o driver antigo `mysql:mysql-connector-java` para as coordenadas atuais `com.mysql:mysql-connector-j`, deixando a versão sob gerenciamento do Spring Boot quando possível.
- [] Remover os repositórios de snapshots quando nenhuma dependência snapshot for utilizada.
- [] Gerar e inspecionar a árvore de dependências para identificar versões duplicadas ou incompatíveis.
- [] Executar compilação e testes após cada grupo de mudanças no `pom.xml`.
- [] Registrar no fluxo qualquer incompatibilidade que exija alteração de código.

**Arquivos envolvidos:** `pom.xml`.

**Critério de aceite:** o Maven não apresenta avisos de modelo malformado, não depende de repositórios snapshot e usa um conjunto coerente de bibliotecas gerenciado pelo parent do Spring Boot.

### 1.6. Simplificar e conferir a configuração Spring MVC

- [] Decidir se o projeto usará a autoconfiguração do Spring Boot ou configuração MVC manual; para a versão básica, preferir a autoconfiguração quando ela atender às telas existentes.
- [] Avaliar a necessidade de `SpringInitConfig`, pois uma aplicação Spring Boot empacotada como JAR normalmente não precisa desse inicializador de servlet.
- [] Corrigir ou remover `RootConfig`:
  - [] o pacote configurado atualmente é `br.douglas.fin`, mas o código está em `com.douglas`;
  - [] `@EnableWebMvc` pode desativar partes úteis da autoconfiguração do Spring Boot.
- [] Avaliar se os beans manuais de Thymeleaf em `SpringMvcConfig` são necessários.
- [] Se a configuração manual for mantida, corrigir `viewResolver.setViewNames`, pois valores como `.html` não representam corretamente padrões de nomes de views.
- [] Conferir os caminhos usados nos templates:
  - [] `/css/**`;
  - [] `/js/**`;
  - [] imagens e outros recursos estáticos.
- [] Garantir que o JavaScript de cadastro seja servido; a configuração atual adiciona explicitamente apenas o caminho de CSS.
- [] Remover páginas e caminhos antigos em `META-INF/resources/WEB-INF/views` se não fizerem parte do fluxo Spring Boot/Thymeleaf.
- [] Abrir cada rota principal e confirmar que o template e seus recursos carregam sem erro 404.

**Arquivos envolvidos:** `FinApplication.java`, `RootConfig.java`, `SpringInitConfig.java`, `SpringMvcConfig.java`, templates e diretórios `static`.

**Critério de aceite:** a aplicação inicia com uma única estratégia de configuração, resolve todas as views e entrega CSS, JavaScript e imagens corretamente.

### 1.7. Criar um ambiente de testes isolado

- [] Criar `src/test/resources/application-test.properties`.
- [] Ativar a configuração por meio do profile `test`.
- [] Escolher o banco de testes:
  - [] MySQL em uma base separada para máxima fidelidade;
  - [] Testcontainers com MySQL para testes reproduzíveis;
  - [] H2 apenas se as diferenças de SQL, enums e datas forem avaliadas e aceitas.
- [] Usar nome, usuário e senha diferentes do banco de desenvolvimento.
- [] Garantir que os testes possam recriar ou limpar somente o banco de testes.
- [] Fazer migrations serem aplicadas também no ambiente de testes.
- [] Impedir que testes apontem para `controlefinanceiro` ou qualquer base com dados de uso.
- [] Configurar dados mínimos para autenticação e para cada cenário testado.
- [] Atualizar `FinApplicationTests` para ativar o profile de teste.
- [] Adicionar inicialmente um teste de carregamento de contexto que não dependa do banco de desenvolvimento.
- [] Documentar o comando de execução dos testes.

**Arquivos envolvidos:** `src/test/resources/application-test.properties`, testes em `src/test/java`, migrations e `pom.xml` se Testcontainers ou H2 forem adotados.

**Critério de aceite:** `mvnw.cmd test` pode ser executado repetidamente sem alterar dados locais de desenvolvimento e sem exigir ajustes manuais entre execuções.

### 1.8. Criar um roteiro de inicialização e diagnóstico

- [] Acrescentar ao `README.md` uma sequência completa:
  1. instalar os requisitos;
  2. criar/configurar o banco;
  3. definir as variáveis de ambiente;
  4. compilar;
  5. executar os testes;
  6. iniciar a aplicação;
  7. acessar a URL local.
- [] Documentar os comandos para Windows e, se o projeto precisar suportá-los, Linux/macOS.
- [] Registrar erros comuns e suas verificações:
  - [] porta do MySQL indisponível;
  - [] banco inexistente;
  - [] credenciais inválidas;
  - [] Java em versão incorreta;
  - [] migration incompatível;
  - [] porta da aplicação ocupada.
- [] Informar onde os logs aparecem e como aumentar o nível de log durante o diagnóstico.
- [] Evitar `show-sql` e stack traces detalhados como padrão fora do desenvolvimento.

**Arquivos envolvidos:** `README.md`, `application.properties`, `logback.xml`.

**Critério de aceite:** seguindo o roteiro desde um banco vazio, a aplicação compila, os testes executam e a tela de login abre com seus recursos estáticos.

### Ordem recomendada dentro do tópico 1

1. Corrigir o `pom.xml` e escolher versões estáveis.
2. Restaurar o Maven Wrapper.
3. Separar configurações e credenciais.
4. Criar/versionar o esquema do banco.
5. Simplificar a configuração MVC.
6. Criar o profile e o banco de testes.
7. Escrever e validar o roteiro do `README.md` em uma preparação do zero.

**Tópico 1 concluído quando:** outra pessoa consegue obter o projeto, configurar um banco vazio, executar `mvnw.cmd test`, iniciar a aplicação e abrir a tela de login seguindo apenas os arquivos versionados e o `README.md`, sem receber credenciais reais e sem depender de configurações ocultas da máquina original.

## 2. Corrigir cadastro, autenticação e primeiro acesso

- [] Padronizar os campos entre `cadastroView.html`, `UserDTO` e o controlador.
- [] Usar um campo numérico de renda fixa no formulário, sem vinculá-lo à lista de rendas do `UserModel`.
- [] Validar campos obrigatórios, login duplicado, senha e confirmação de senha no servidor.
- [] Definir a data de cadastro no servidor.
- [] Corrigir o redirecionamento após o cadastro para uma rota existente.
- [] Alterar `DefaultUserManager` para buscar pelo login, em vez do nome da pessoa.
- [] Tratar usuário autenticado sem cadastro financeiro correspondente.
- [] Verificar a existência de ciclo antes de acessar o primeiro elemento da lista.
- [] Encaminhar usuários sem ciclo para a configuração inicial.
- [] Usar campo de senha oculto e apresentar mensagens de falha no login.
- [] Disponibilizar logout no menu.

**Concluído quando:** uma conta nova conseguir cadastrar-se, entrar, configurar o primeiro ciclo e sair sem erro.

## 3. Isolar os dados por usuário

- [] Filtrar a listagem de débitos pelo usuário autenticado.
- [] Aplicar o filtro de proprietário nas consultas de edição e exclusão de todos os módulos.
- [ ] Conferir a propriedade do registro antes de salvar uma atualização.
- [ ] Obter o proprietário pela autenticação, sem confiar no usuário enviado pelo formulário.
- [ ] Conferir se o ciclo selecionado pertence ao usuário autenticado.
- [ ] Substituir exclusões via GET por operações POST/DELETE com proteção CSRF.
- [ ] Tratar IDs inexistentes e acessos não autorizados com respostas adequadas.

**Concluído quando:** duas contas distintas não conseguirem listar, editar ou excluir os dados uma da outra, inclusive alterando IDs nas requisições.

## 4. Definir e implementar períodos e ciclos

- [ ] Definir se a versão básica terá um ou vários ciclos por usuário.
- [ ] Se houver vários ciclos, permitir selecionar, listar e editar cada um no perfil.
- [ ] Definir a regra de abertura, fechamento e vencimento.
- [ ] Definir o comportamento para dias 29, 30 e 31 em meses mais curtos.
- [ ] Corrigir a virada de dezembro/janeiro em `DateUtils`.
- [ ] Calcular datas em variáveis locais, sem estado compartilhado no componente.
- [ ] Adotar uma única regra de intervalo, por exemplo: início incluído e próximo início excluído.
- [ ] Aplicar a mesma regra nas consultas dos repositórios e nos filtros dos serviços.
- [ ] Remover o uso indiscriminado do primeiro ciclo encontrado.
- [ ] Relacionar cada fatura ao ciclo correspondente.
- [ ] Garantir unicidade da fatura por usuário, ciclo e período.

**Concluído quando:** cada lançamento pertencer ao período correto, sem duplicação ou omissão nas datas de fronteira, inclusive na virada de ano.

## 5. Completar os cadastros e as alterações

### 5.1. Receitas variáveis

- [ ] Validar valor, descrição e data.
- [ ] Corrigir `findByUser_id` para receber o tipo correto do ID.
- [ ] Corrigir o retorno da consulta que seleciona receitas, mas declara `List<BillModel>`.
- [ ] Conferir cadastro, edição e exclusão preservando o proprietário.
- [ ] Corrigir/remover a navegação para a rota de cadastro não implementada.

### 5.2. Gastos fixos

- [ ] Buscar o gasto pelo ID solicitado e pelo usuário, em vez do primeiro gasto da lista.
- [ ] Preservar a data inicial durante a edição.
- [ ] Permitir definir o estado ativo/inativo e a data final.
- [ ] Evitar reativação automática ao atualizar.
- [ ] Definir como mudanças de valor passam a valer sem alterar períodos anteriores.
- [ ] Conferir a compatibilidade dos valores gravados com `StateType` e seu conversor.

### 5.3. Renda fixa

- [ ] Implementar `FixedIncomeService` e o fluxo de manutenção da renda.
- [ ] Permitir cadastrar e alterar o valor com uma data de início de vigência.
- [ ] Encerrar a vigência anterior quando necessário.
- [ ] Preservar os valores usados nos períodos anteriores.

### 5.4. Débitos e compras

- [ ] Criar um campo próprio para o ID do ciclo no DTO.
- [ ] Corrigir o seletor que atualmente usa o ID do débito para selecionar o ciclo.
- [ ] Salvar o ciclo escolhido e validado pelo servidor.
- [ ] Conferir cadastro e edição sem sobrescrever outro lançamento.
- [ ] Validar valor, data, tipo de compra, forma de pagamento e número de parcelas.
- [ ] Exigir identificação do comprador quando a compra for de terceiros.

### 5.5. Regras comuns aos formulários

- [ ] Padronizar DTOs e conversões usados nos cadastros.
- [ ] Exibir mensagens de validação preservando os dados preenchidos.
- [ ] Permitir centavos nos campos monetários e definir precisão no banco.
- [ ] Padronizar entrada e exibição das datas.
- [ ] Tratar valores nulos e inválidos nos conversores conforme a regra de cada campo.

**Concluído quando:** cada módulo permitir cadastrar, consultar, alterar e excluir ou encerrar registros, respeitando proprietário e vigência.

## 6. Implementar parcelamento e compras de terceiros

- [ ] Definir se o valor informado na compra parcelada é o total ou o valor da parcela.
- [ ] Distribuir as parcelas entre os períodos correspondentes.
- [ ] Definir o vencimento da primeira parcela.
- [ ] Tratar arredondamento para que a soma das parcelas seja igual ao total da compra.
- [ ] Definir como editar ou cancelar compras com parcelas já contabilizadas.
- [ ] Definir como registrar recebimentos/reembolsos de terceiros.
- [ ] Separar valores próprios, de terceiros e recebidos no resumo.
- [ ] Definir como débitos, crédito e reembolsos afetam o saldo, evitando dupla contagem.

**Concluído quando:** uma compra parcelada afetar os períodos corretos e os valores de terceiros tiverem tratamento explícito no saldo.

## 7. Concluir a fatura, o saldo e o histórico

- [ ] Centralizar os cálculos financeiros usados pelo painel e pela tela de contas.
- [ ] Calcular receita total, despesa total e saldo conforme as regras definidas.
- [ ] Considerar a vigência das receitas e despesas fixas no período consultado.
- [ ] Considerar parcelas e valores de terceiros conforme a etapa anterior.
- [ ] Definir se períodos encerrados serão congelados ou recalculados a partir de dados históricos.
- [ ] Implementar o fluxo de fechamento/persistência conforme essa decisão.
- [ ] Definir o efeito de alterações e exclusões em períodos encerrados.
- [ ] Evitar criação duplicada de faturas em acessos simultâneos.
- [ ] Permitir consultar períodos anteriores e filtrar por ciclo.
- [ ] Implementar o botão “Detalhar” com os lançamentos que compõem os totais.

**Concluído quando:** os totais puderem ser conferidos pelos lançamentos e o histórico continuar correto após mudanças nos cadastros.

## 8. Finalizar painel e navegação

- [ ] Substituir os textos de teste do painel por receita, despesa e saldo reais.
- [ ] Mostrar o período calculado, removendo a data fixa de 2025.
- [ ] Exibir o nome do usuário e os atalhos principais no menu.
- [ ] Corrigir links sem destino e padronizar as rotas dos formulários.
- [ ] Ordenar explicitamente as receitas recentes e limitar a cinco registros.
- [ ] Limitar os maiores gastos fixos a cinco registros, com o filtro de vigência adequado.
- [ ] Apresentar descrições legíveis dos enums, valores em reais e datas padronizadas.
- [ ] Mostrar mensagens para listas vazias, sucesso e erro.
- [ ] Ajustar tabelas, rótulos, títulos e layout para uso em telas menores.
- [ ] Remover ou identificar templates antigos e páginas de teste sem uso.

**Concluído quando:** o usuário conseguir realizar todo o fluxo pelos menus e entender os valores exibidos sem conhecer a implementação.

## 9. Validar a versão básica de ponta a ponta

Execute verificações específicas ao terminar cada etapa. Nesta etapa final, valide o fluxo integrado no banco de testes.

- [ ] Testar cadastro, login, primeiro acesso e logout.
- [ ] Testar isolamento entre duas contas.
- [ ] Testar criação, edição, exclusão e encerramento dos registros.
- [ ] Testar datas de abertura, fechamento, fevereiro e virada de ano.
- [ ] Testar parcelas com arredondamento e mudança de período.
- [ ] Testar alteração de renda/gasto fixo preservando o histórico.
- [ ] Conferir os totais manualmente com um conjunto pequeno de lançamentos conhecidos.
- [ ] Confirmar que painel, listagem e detalhes apresentam os mesmos totais.
- [ ] Criar testes automatizados para as regras financeiras e os controles de acesso.
- [ ] Atualizar as instruções de execução e registrar limitações conhecidas.

**Concluído quando:** o fluxo completo funcionar com dados novos e os testes das regras essenciais passarem.

## 10. Melhorias após a versão básica

- [ ] Permitir categorias/tipos de gasto personalizados, conforme anotado no log.
- [ ] Refinar identidade visual e responsividade.
- [ ] Padronizar nomes de classes, campos e arquivos.
- [ ] Avaliar filtros adicionais, busca, paginação e exportação conforme a necessidade de uso.

Estas melhorias não devem atrasar a correção do acesso, dos períodos, dos cadastros e dos cálculos.
