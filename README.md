# Sistema Atlantis — Aplicação Web (AV5 / ATVV)

Evolução do sistema **Atlantis** (originalmente uma aplicação CLI, ATVIII) para
uma **aplicação web completa com banco de dados**, conforme a atividade ATVV.

Mantém todo o domínio do sistema original — clientes (titulares e dependentes),
endereços, telefones, documentos e o controle de acomodações construído com o
**padrão de projeto Builder** — e acrescenta persistência em banco de dados,
camada de serviço, uma **API REST** e um **frontend Next.js**.

## Arquitetura

```
┌──────────────────────────┐        HTTP/JSON         ┌───────────────────────────┐
│  Frontend (Next.js + TS)  │  ───────────────────▶   │  Backend (Spring Boot 3)   │
│  React, App Router        │   /api/* (proxy reverso) │  REST API + Spring Data JPA │
│  porta 3000               │  ◀───────────────────   │  porta 8080 · banco H2      │
└──────────────────────────┘                          └───────────────────────────┘
```

O backend ainda expõe, opcionalmente, uma interface **Thymeleaf** server-rendered
em `http://localhost:8080` — útil para usar o sistema sem o frontend Next.

## Stack

| Camada | Tecnologia |
|--------|-----------|
| Frontend | **Next.js 14 + TypeScript** (App Router, React 18) |
| Backend | **Java 17 + Spring Boot 3** (Web MVC + REST) |
| Persistência | Spring Data JPA / Hibernate |
| Banco de dados | **H2 em modo arquivo** (zero configuração, dados em `./data/`) |
| Build backend | Maven (com wrapper `mvnw`) |
| UI alternativa | Thymeleaf + CSS (servida pelo backend) |

> O banco H2 em arquivo não exige nenhum servidor instalado: o arquivo
> `data/atlantis.mv.db` é criado automaticamente na primeira execução e os dados
> persistem entre reinícios.

## Como executar

Pré-requisitos: **JDK 17** e **Node.js 18+**.

### 1. Backend (porta 8080)

```bash
cd backend
# Windows
.\mvnw.cmd spring-boot:run
# Linux / macOS
./mvnw spring-boot:run
```

### 2. Frontend (porta 3000)

```bash
cd frontend
npm install      # apenas na primeira vez
npm run dev
```

Abra **http://localhost:3000**. As chamadas a `/api/*` são redirecionadas
automaticamente para o backend em `:8080` (configurado em `frontend/next.config.mjs`),
então não há configuração de CORS a fazer em desenvolvimento.

Outros endereços úteis:

- API REST direta: `http://localhost:8080/api/dashboard`, `/api/acomodacoes`, etc.
- UI Thymeleaf (alternativa): `http://localhost:8080`
- Console do banco H2: `http://localhost:8080/h2-console`
  (JDBC URL `jdbc:h2:file:./data/atlantis`, usuário `sa`, senha em branco)

### Testes e empacotamento (backend)

```bash
cd backend
./mvnw test
./mvnw clean package
java -jar target/atlantis-1.0.0.jar
```

## API REST

| Método | Rota | Descrição |
|--------|------|-----------|
| GET    | `/api/dashboard` | Totais + hóspedes acomodados |
| GET    | `/api/acomodacoes` | Catálogo de acomodações |
| GET    | `/api/clientes` · `/api/clientes/titulares` | Lista (todos / só titulares) |
| GET    | `/api/clientes/{id}` | Detalhe do cliente |
| POST   | `/api/clientes/titulares` | Cadastra titular (com endereço/telefone) |
| POST   | `/api/clientes/{titularId}/dependentes` | Cadastra dependente |
| POST   | `/api/clientes/{id}/documentos` · `/telefones` | Anexa documento / telefone |
| DELETE | `/api/clientes/{id}` | Remove cliente |
| GET    | `/api/hospedagens` · `/api/hospedagens/ativas` | Hospedagens (todas / ativas) |
| POST   | `/api/hospedagens` | Registra hospedagem (check-in) |
| PATCH  | `/api/hospedagens/{id}/encerrar` | Check-out |

## Funcionalidades (todas herdadas do CLI + banco de dados)

- **Clientes** — titulares com endereço e telefone; dependentes vinculados a um
  titular; documentos (CPF, RG, Passaporte) e telefones; listagem e detalhe.
- **Acomodações** — catálogo dos 6 tipos da Tabela 1 (ATVIII), construído via o
  padrão Builder e persistido no banco na inicialização.
- **Hospedagens** — *controle de hospedagem*: registra quais hóspedes estão
  acomodados e em qual acomodação (check-in), com encerramento (check-out) e
  histórico.
- **Painel** — visão geral com totais e hóspedes atualmente acomodados.

## Padrão de projeto Builder

O padrão exigido na ATVIII foi preservado e é efetivamente usado para popular o
banco (não há valores "chumbados" na carga):

```
dominio/builder/
├── Construtor<T>              (interface)
├── ConstrutorAcomodacao       (construtor concreto, com setters encadeáveis)
├── Diretor<T>                 (diretor abstrato)
└── diretores/
    ├── DiretorSolteiroSimples
    ├── DiretorSolteiroMais
    ├── DiretorCasalSimples
    ├── DiretorFamiliaSimples
    ├── DiretorFamiliaMais
    └── DiretorFamiliaSuper
```

Cada Diretor encapsula a "receita" de um tipo de acomodação. Na inicialização,
`AcomodacaoService.inicializarCatalogo()` executa todos os diretores e persiste
o resultado. O teste `DiretoresAcomodacaoTest` valida cada configuração contra a
Tabela 1.

### Tabela 1 — definições de acomodações

| Nome | Cama solteiro | Cama casal | Suíte | Climatização | Garagem |
|------|:---:|:---:|:---:|:---:|:---:|
| Casal Simples   | 0 | 1 | 1 | Sim | 1 |
| Família Simples | 2 | 1 | 1 | Sim | 1 |
| Família Mais    | 5 | 1 | 2 | Sim | 2 |
| Família Super   | 6 | 2 | 3 | Sim | 2 |
| Solteiro Simples| 1 | 0 | 1 | Sim | 0 |
| Solteiro Mais   | 0 | 1 | 1 | Sim | 1 |

## Estrutura do projeto

```
.
├── backend/                             ← BACKEND (Java 17 / Spring Boot)
│   ├── pom.xml · mvnw · mvnw.cmd
│   └── src/main/
│       ├── java/tech/kaffa/atlantis/
│       │   ├── AtlantisApplication.java
│       │   ├── config/                  InicializadorDados (seed Builder) + CORS
│       │   ├── dominio/
│       │   │   ├── builder/             padrão Builder (Construtor, Diretor, diretores)
│       │   │   ├── enums/               NomeAcomodacao, TipoDocumento
│       │   │   └── modelo/              entidades JPA (Cliente, Telefone, Endereco,
│       │   │                            Documento, Acomodacao, Hospedagem)
│       │   ├── repositorio/             repositórios Spring Data JPA
│       │   ├── servico/                 regras de negócio
│       │   ├── api/                     controllers REST + DTOs (/api)
│       │   └── web/                     controllers MVC (Thymeleaf) + forms
│       └── resources/
│           ├── application.properties
│           └── static/css/ · templates/ (UI Thymeleaf)
└── frontend/                            ← FRONTEND (Next.js / TypeScript)
    ├── next.config.mjs                   proxy /api → :8080
    └── src/
        ├── app/                          páginas (App Router): painel, clientes,
        │                                 acomodações, hospedagens
        ├── components/                   Sidebar, primitivos de UI
        └── lib/                          cliente da API, tipos, formatação
```

## Modelo de dados

`clientes` (auto-relacionamento titular→dependentes) · `enderecos` (1:1 com
cliente) · `telefones` (N:1) · `documentos` (N:1) · `acomodacoes` · `hospedagens`
(N:1 com cliente e acomodação; `data_saida` nula = hóspede acomodado).
