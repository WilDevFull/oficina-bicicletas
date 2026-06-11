# API - Oficina de Manutenção de Bicicletas

Backend REST desenvolvido em **Spring Boot** para a gestão de uma oficina de manutenção de bicicletas. Serve como base para a aplicação de Frontend da disciplina.

A API permite cadastrar clientes, suas bicicletas, o catálogo de serviços da oficina e as ordens de serviço (consertos), com todas as operações de **cadastro, consulta, atualização e exclusão (CRUD)**.

---

## Tecnologias

- **Java 17**
- **Spring Boot 3.4.1** (Web, Data JPA, Validation)
- **H2 Database** (banco em memória — padrão, não exige instalação)
- **PostgreSQL / NeonDB** (opcional, basta descomentar a configuração)
- **springdoc-openapi (Swagger UI) 2.7.0**
- **Maven** (gerenciador de dependências e build)

---

## Como executar

> Pré-requisitos: ter o **JDK 17+** e o **Maven** instalados, além de **conexão com a internet** na primeira execução (para baixar as dependências).

A partir da pasta raiz do projeto:

```bash
mvn spring-boot:run
```

Ou abra a pasta direto na sua IDE (IntelliJ IDEA, Eclipse, VS Code) e rode a classe `OficinaBicicletasApplication`.

A aplicação sobe em **http://localhost:8080**. Ao iniciar, alguns dados de exemplo já são inseridos automaticamente (2 clientes, 2 bicicletas, 3 serviços e 1 ordem de serviço).

### Endereços úteis

| O que | URL |
|---|---|
| Documentação interativa (Swagger UI) | http://localhost:8080/swagger-ui.html |
| Especificação OpenAPI (JSON) | http://localhost:8080/v3/api-docs |
| Console do banco H2 | http://localhost:8080/h2-console |

No console do H2 use: **JDBC URL** `jdbc:h2:mem:oficinadb` · **usuário** `sa` · **senha** (em branco).

---

## Estrutura de pacotes

A organização segue uma **arquitetura em camadas**, em que cada pacote tem uma única responsabilidade:

```
com.oficina.bicicletas
├── model          → entidades JPA (viram tabelas no banco)
├── dto            → objetos de entrada/saída da API (separados das entidades)
├── repository     → interfaces de acesso ao banco (Spring Data JPA)
├── service        → regras de negócio e conversão entidade <-> DTO
├── controller     → endpoints REST (recebem a requisição e respondem)
├── exception      → exceções próprias + tratamento global de erros
└── config         → configuração do Swagger e carga de dados inicial
```

---

## Modelo de dados e relacionamentos

São **4 entidades** com os relacionamentos exigidos:

- **Cliente** `1 → N` **Bicicleta** — um cliente pode ter várias bicicletas.
- **Bicicleta** `1 → N` **OrdemServico** — uma bicicleta tem um histórico de ordens.
- **OrdemServico** `N ↔ N` **Servico** — uma ordem usa vários serviços, e um serviço aparece em várias ordens (tabela de junção `ordem_servico_servico`).

```
Cliente ──< Bicicleta ──< OrdemServico >──< Servico
   1        N    1            N      N        N
```

---

## Uso de DTO

O projeto separa claramente **os dados que trafegam pela API** das **entidades internas**:

- **`...RequestDTO`** → o que a API aceita receber. Ex.: ao cadastrar uma bicicleta, recebemos apenas o `clienteId` (um número), e não um objeto `Cliente` inteiro.
- **`...ResponseDTO`** → o que a API devolve, já pronto para o frontend (ex.: a ordem de serviço já vem com o `valorTotal` calculado e a lista de serviços).

Isso evita expor a estrutura interna do banco, impede problemas de recursão no JSON e permite validar os dados de entrada com anotações como `@NotBlank` e `@NotNull`.

---

## Endpoints

Cada recurso oferece o CRUD completo:

| Método | Caminho | Descrição |
|---|---|---|
| GET | `/api/clientes` | Lista todos os clientes |
| GET | `/api/clientes/{id}` | Busca um cliente |
| POST | `/api/clientes` | Cadastra um cliente |
| PUT | `/api/clientes/{id}` | Atualiza um cliente |
| DELETE | `/api/clientes/{id}` | Exclui um cliente |
| GET | `/api/bicicletas` | Lista todas as bicicletas |
| GET | `/api/bicicletas/{id}` | Busca uma bicicleta |
| GET | `/api/bicicletas/cliente/{clienteId}` | Bicicletas de um cliente |
| POST | `/api/bicicletas` | Cadastra uma bicicleta |
| PUT | `/api/bicicletas/{id}` | Atualiza uma bicicleta |
| DELETE | `/api/bicicletas/{id}` | Exclui uma bicicleta |
| GET | `/api/servicos` | Lista o catálogo de serviços |
| GET | `/api/servicos/{id}` | Busca um serviço |
| POST | `/api/servicos` | Cadastra um serviço |
| PUT | `/api/servicos/{id}` | Atualiza um serviço |
| DELETE | `/api/servicos/{id}` | Exclui um serviço |
| GET | `/api/ordens-servico` | Lista todas as ordens |
| GET | `/api/ordens-servico/{id}` | Busca uma ordem |
| GET | `/api/ordens-servico/bicicleta/{bicicletaId}` | Histórico de uma bicicleta |
| POST | `/api/ordens-servico` | Abre uma ordem (calcula o valor total) |
| PUT | `/api/ordens-servico/{id}` | Atualiza/muda o status da ordem |
| DELETE | `/api/ordens-servico/{id}` | Exclui uma ordem |

---

## Exemplos de requisições

**Criar um cliente** — `POST /api/clientes`
```json
{
  "nome": "Carlos Pereira",
  "cpf": "11122233344",
  "telefone": "(81) 98888-7777",
  "email": "carlos@email.com"
}
```

**Cadastrar uma bicicleta para o cliente de id 1** — `POST /api/bicicletas`
```json
{
  "marca": "Specialized",
  "modelo": "Rockhopper",
  "cor": "Azul",
  "aro": 29,
  "numeroSerie": "SN-100",
  "clienteId": 1
}
```

**Cadastrar um serviço** — `POST /api/servicos`
```json
{
  "nome": "Alinhamento de roda",
  "descricao": "Alinhamento e centragem do aro",
  "preco": 35.00
}
```

**Abrir uma ordem de serviço** (o `valorTotal` é calculado pela soma dos serviços) — `POST /api/ordens-servico`
```json
{
  "bicicletaId": 1,
  "descricaoProblema": "Roda dianteira empenada",
  "servicoIds": [1, 2]
}
```

**Concluir uma ordem** (registra a data de conclusão automaticamente) — `PUT /api/ordens-servico/1`
```json
{
  "bicicletaId": 1,
  "descricaoProblema": "Roda dianteira empenada",
  "status": "CONCLUIDA",
  "servicoIds": [1, 2]
}
```

Os status possíveis de uma ordem são: `ABERTA`, `EM_ANDAMENTO`, `CONCLUIDA`, `CANCELADA`.

---

## Regras de negócio implementadas

- **CPF único**: não é possível cadastrar dois clientes com o mesmo CPF.
- **Valor total automático**: ao abrir/atualizar uma ordem, o valor é a soma dos preços dos serviços escolhidos.
- **Data de conclusão automática**: ao mudar o status para `CONCLUIDA`, a data de conclusão é preenchida sozinha.
- **Validação de existência**: a API verifica se o cliente, a bicicleta e os serviços informados realmente existem antes de gravar.
- **Tratamento de erros**: respostas padronizadas para "não encontrado" (404), regra de negócio violada (400) e conflito de dados (409).

---

## Trocar o H2 pelo PostgreSQL / NeonDB

1. No `pom.xml`, descomente a dependência do `postgresql`.
2. No `application.properties`, comente as linhas do H2 e descomente/ajuste as do PostgreSQL com a URL, o usuário e a senha do seu banco (no NeonDB, mantenha `?sslmode=require`).
3. Rode novamente. As tabelas são criadas automaticamente pelo Hibernate (`ddl-auto=update`).
