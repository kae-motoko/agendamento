# Desafio Técnico - Gestão de Agendamentos Domiciliares

Este microsserviço realiza o gerenciamento de agendamentos domiciliares, permitindo o cadastro, consulta e atualização de status de agendamento.

## 🚀 Tecnologias e Stack

* **Java 21** 
* **Spring Boot 4.x**
* **Spring Data JPA + H2**
* **Maven**
* **SpringDoc OpenAPI** (Swagger)
* **Testes Unitários com JUnit5 e Mockito** 
* **Testcontainers** 
* **Docker & Docker Compose para Kafka**

## 🔐 Segurança e Configuração (Spring Profiles)

A aplicação utiliza **Spring Profiles** para gerir diferentes ambientes. O perfil padrão é o `local`.

### 1. Variáveis de Ambiente
As configurações sensíveis são injetadas via variáveis de ambiente. Na raiz do projeto, você deve criar um arquivo `.env` para o Docker e garantir que as variáveis existam no seu terminal ou IDE.

**Variáveis suportadas:**
* `H2_USER`: User do banco de dados (Default: `sa`)
* `H2_PASS`: Senha do banco de dados (Default: `password`)
* `SPRING_PROFILES_ACTIVE`: Perfil ativo (Ex: `local`, `prod`)
* 
## 🚀 Como Rodar o Projeto

### Pré-requisitos
Para compilar e rodar a aplicação, certifique-se de possuir instalado em sua máquina:
1. **Java Development Kit (JDK) 21** ou superior.
2. **Apache Maven 3.8+** (ou utilize o wrapper `./mvnw` incluso).
3. **Docker e Docker Compose** (necessário para subir o Kafka local ou executar os testes de integração com Testcontainers).

### Passo 1: Subir a Infraestrutura de Mensageria (Kafka)
Na raiz do projeto (onde encontra-se o arquivo `docker-compose.yml`), execute o comando abaixo no terminal para iniciar o broker do Apache Kafka:


⚠️ **Aviso Importante**: Antes de executar o comando, garanta que as portas 9092 e 9093 não estejam sendo utilizadas por outros serviços locais na sua máquina, para evitar falhas de _bind_ no host.
```bash
docker compose up -d
```

### Passo 2: Compilar e Construir a Aplicação
Execute a fase de empacotamento do Maven para baixar as dependências, validar o código e gerar o artefato executável:

```bash
./mvnw clean package -DskipTests
```
(Caso queira rodar a suíte de testes completa incluindo os testes de integração com Testcontainers, remova o argumento -DskipTests, garantindo que o daemon do Docker esteja em execução).

### Passo 3: Executar a Aplicação
Você pode iniciar o microserviço executando o jar gerado ou diretamente através do plugin do Maven:
```bash
./mvnw spring-boot:run
```
A aplicação iniciará por padrão na porta 8080.

## 🔍 Acesso ao Banco de Dados In-Memory (H2 Console)

Durante a execução, você pode visualizar e inspecionar a tabela de agendamentos no banco H2 acessando:

* **URL**: http://localhost:8080/h2-console
* **JDBC URL**: jdbc:h2:mem:agendamentodb
* **Username**: sa
* **Password**: (deixe em branco)

## 📖 Documentação da API (Swagger)
Com a aplicação rodando, acesse a interface interativa para testar os endpoints:
👉 http://localhost:8080/swagger-ui.html

## ✉️ Exemplos de Requisições (cURL)

As respostas de sucesso da API utilizam um **Envelope Padronizado** contendo as chaves data (conteúdo útil), message (legenda de sucesso) e timestamp.

### 1. Criar um Novo Agendamento (POST)
_Nota: A data do agendamento deve ser sempre configurada no futuro para respeitar as regras de negócio._

```bash
curl -X POST http://localhost:8080/api/v1/agendamentos \
  -H "Content-Type: application/json" \
  -d '{
    "pacienteNome": "Maria Oliveira",
    "pacienteCpf": "123.456.789-01",
    "dataAgendamento": "2026-10-15T14:30:00"
  }'   
```

* Resposta esperada (HTTP 201 Created):

```json
{
  "data": {
    "id": "7b8e5c1d-61ef-4a92-91f8-0cf75d18dca4",
    "pacienteNome": "Maria Oliveira",
    "pacienteCpf": "12345678901",
    "dataAgendamento": "2026-10-15T14:30:00",
    "status": "PENDENTE",
    "observacao": null,
    "criadoEm": "2026-05-20T01:15:00"
  },
  "message": "Agendamento criado com sucesso",
  "timestamp": "2026-05-20T01:15:00.123456"
}
```
### 2. Listar Agendamentos de Forma Paginada e Filtrada (GET)
Retorna os agendamentos cadastrados aplicando paginação e filtro condicional por status (valores válidos: PENDENTE, CONFIRMADO, CANCELADO).

```bash
curl -X GET "http://localhost:8080/api/v1/agendamentos?pagina=0&tamanho=5&status=PENDENTE" 
```

### 3. Buscar Agendamento por ID Específico (GET)
Substitua o UUID do exemplo pelo identificador gerado na criação do agendamento.

```bash
curl -X GET http://localhost:8080/api/v1/agendamentos/7b8e5c1d-61ef-4a92-91f8-0cf75d18dca4
```

### 4. Atualizar Status para Confirmado (PATCH)
Substitua o UUID do exemplo pelo identificador gerado na criação do agendamento.

```bash
curl -X PATCH http://localhost:8080/api/v1/agendamentos/7b8e5c1d-61ef-4a92-91f8-0cf75d18dca4/status \
  -H "Content-Type: application/json" \
  -d '{
    "status": "CONFIRMADO",
    "observacao": "Confirmado após contato telefônico com o paciente."
  }'
  ```

### 5. Cenário de Falha na Validação Semântica (PATCH)
Tentar cancelar um agendamento sem informar o campo de observação obrigatório disparará a regra de negócio do Caso de Uso.
```bash
curl -X PATCH http://localhost:8080/api/v1/agendamentos/7b8e5c1d-61ef-4a92-91f8-0cf75d18dca4/status \
  -H "Content-Type: application/json" \
  -d '{
    "status": "CANCELADO",
    "observacao": ""
  }'
  ```

* Resposta esperada (HTTP 400 Bad Request):

```json
{
  "codigo": "CAMPO_OBSERVACAO_INVALIDO",
  "mensagem": "A observação é obrigatória ao cancelar um agendamento",
  "timestamp": "2026-05-20T01:20:00.987654"
}
```

## 🗂️ Coleção de Requisições (Bruno)

Para facilitar os testes e a exploração dos endpoints de forma visual, este repositório inclui uma **Collection** pré-configurada para o [Bruno](https://www.usebruno.com/) — um cliente de API open-source, na pasta `collection`.

### Como importar e utilizar:

1. **Instale o Bruno:** Caso ainda não o possua, realize o download gratuito no [site oficial](https://www.usebruno.com/downloads).
2. **Abra a Collection:**
    * Inicie o aplicativo Bruno.
    * Clique em **Open Collection** na tela inicial.
    * Navegue até a raiz deste repositório e selecione a pasta da collection (ex: `bruno-collection` ou o nome que você definiu para o diretório).
3. **Realize os Testes:** Todos os cenários (criação, busca, listagem com paginação e atualização de status) já estão mapeados com os *payloads* de exemplo. Com a aplicação rodando localmente, basta disparar as requisições.


📡 Integração e Eventos (Mensageria)
------------------------------------

Como diferencial do projeto, o microsserviço está integrado a um broker Apache Kafka utilizando uma arquitetura orientada a eventos para notificar consumidores externos de forma assíncrona.

Sempre que um novo agendamento é criado com sucesso, um evento de notificação é publicado no tópico agendamento-criado.

🧠 Decisões Arquiteturais 
--------------------------------------------

### 1\. Adoção Rigorosa da Arquitetura Hexagonal (Clean Architecture)

*   **Decisão:** Manter o pacote domain totalmente agnóstico de frameworks. As Entidades de domínio (Agendamento) e os Casos de Uso não possuem dependências de bibliotecas externas, como Spring, JPA/Hibernate, Jackson ou Lombok.

*   **Porquê:** Para garantir que as regras de negócio fiquem isoladas e protegidas contra mudanças de infraestrutura. Se houver a troca do framework web (ex: migrar para Quarkus) ou do banco de dados (ex: MongoDB), o domínio permanece intacto, exigindo apenas a substituição ou adição de novos _adapters_ nas bordas.


### 2\. Isolamento da Classe Main e Ponto de Montagem Declarativo

*   **Decisão:** Isolar a classe principal AgendamentoApplication no pacote frameworks.spring e configurar o _Component Scan_ de forma explícita (scanBasePackages, @EnableJpaRepositories, @EntityScan).

*   **Porquê:** O framework é tratado como um detalhe de infraestrutura. Em vez de colocar a classe Main na raiz e deixar o Spring fazer o _classpath scanning_ automático de tudo, utilizamos um **Ponto de Montagem Declarativo**. Isso deixa documentado no código exatamente onde os _adapters_, o banco de dados e a mensageria se conectam ao Spring.


### 3\. Validação em Camadas: Sintática vs. Semântica

*   **Decisão:** Separar validações estruturais via _Bean Validation_ (@Valid, @NotBlank, @Size, @Pattern no DTO) das validações de regras de negócio (implementadas de forma imperativa nos Casos de Uso).

*   **Porquê:** Validações de formato (ex: CPF com 11 dígitos numéricos ou tamanho mínimo do nome) representam erros de sintaxe da requisição HTTP e devem ser barradas na borda (AgendamentoRequest). Já as regras de negócio (como bloquear agendamentos no passado ou exigir observação em cancelamentos) dependem de estado ou contexto, devendo ser processadas exclusivamente pela camada de domínio.


### 4\. Sanitização e Garantia de Estado Válido na Entidade

*   **Decisão:** Implementar a sanitização do CPF (remoção de caracteres especiais) e as validações defensivas diretamente no construtor ou método _setter_ da entidade de domínio (Agendamento).

*   **Porquê:** Segue a premissa do DDD (_Domain-Driven Design_) de que uma entidade nunca deve existir em um estado inválido. A entidade limpa e garante que o CPF contenha apenas os 11 dígitos estruturais, facilitando cruzamentos no banco e padronizando o payload dos eventos enviados para a mensageria.


### 5\. Imutabilidade nas Bordas com Java Records

*   **Decisão:** Utilizar _Records_ para estruturar todos os DTOs de entrada e saída (AgendamentoRequest, AtualizarStatusRequest, AgendamentoApiResponse).

*   **Porquê:** DTOs representam transferência de estado na rede e devem ser imutáveis. Os _Records_ fornecem imutabilidade nativa de forma concisa, eliminam a necessidade de _boilerplate_ (como anotações do Lombok) e são a estrutura padrão do Java moderno para transporte de dados.


### 6\. Testes de Integração com Testcontainers

*   **Decisão:** Utilizar a biblioteca Testcontainers no AgendamentoControllerIntegrationTest junto com @SpringBootTest para subir um container Docker real do Apache Kafka durante a execução dos testes.

*   **Porquê:** Evita o uso de _mocks_ ou _embedded brokers_ (brokers em memória) que frequentemente não refletem o comportamento do ambiente de produção. O Testcontainers garante que o KafkaEventPublisherAdapter serialize e publique as mensagens corretamente em uma infraestrutura real, eliminando falsos positivos na suíte de testes.