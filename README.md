# Cadastro de Bunnies 🐰

Página de cadastro para fãs do grupo NewJeans (as *Bunnies*). A fã preenche o formulário, recebe uma carteirinha personalizada (o **Bunnies Club Card**) e o cadastro fica salvo em um banco de dados.

Projeto da disciplina de Desenvolvimento Web, feito em duas partes:

1. **Front-end** com HTML, CSS e JavaScript puros, sem frameworks.
2. **Back-end** com Spring Boot e banco de dados H2, integrado ao front-end por `fetch`.

## Funcionalidades

- Formulário com nome, apelido, e-mail, bio, cor do Bunny, integrante favorita (bias), álbum e música favoritos.
- Validação dos campos no navegador (JavaScript) e no servidor (Service), com mensagens de erro.
- Carteirinha gerada pelo JavaScript, com a cor da borda escolhida, o @apelido e o número da carteirinha (id gerado pelo banco).
- Fotos da bias escolhida nas laterais da tela da carteirinha.
- Tabela com todas as Bunnies cadastradas e botão para remover.
- Dados salvos em arquivo: continuam existindo depois de reiniciar o servidor.

## Tecnologias

| Parte | Tecnologias |
|---|---|
| Front-end | HTML, CSS, JavaScript (`fetch`, `async/await`) |
| Back-end | Java 21, Spring Boot 4, Spring Web, Spring Data JPA |
| Banco de dados | H2 (modo arquivo) |

## Estrutura do projeto

```
cadastro-bunnies/
├── frontend/
│   ├── index.html
│   ├── style.css
│   ├── script.js
│   └── img/
└── backend/
    ├── pom.xml
    ├── dados/                  (arquivo do banco H2)
    └── src/main/
        ├── resources/application.properties
        └── java/com/bunnies/backend/
            ├── BackendApplication.java
            ├── model/Bunny.java
            ├── repository/BunnyRepository.java
            ├── service/BunnyService.java
            └── controller/BunnyController.java
```

### Camadas do back-end

| Camada | Responsabilidade |
|---|---|
| `model` | Classe `Bunny`, uma entidade (`@Entity`) que vira a tabela `BUNNY` no banco |
| `repository` | Interface que estende `JpaRepository` e fornece salvar, listar e remover |
| `service` | Regras de negócio e validações |
| `controller` | Recebe as requisições HTTP e devolve as respostas |

Caminho de um cadastro: **site (fetch) → Controller → Service → Repository → banco H2**.

## API

Endereço base: `/bunnies`

| Método | Rota | O que faz | Respostas |
|---|---|---|---|
| GET | `/bunnies` | Lista todas as Bunnies | 200 |
| POST | `/bunnies` | Cadastra uma Bunny (JSON no corpo) | 201 com a Bunny e o id; 400 com a mensagem de erro |
| DELETE | `/bunnies/{id}` | Remove a Bunny pelo id | 204; 404 se não existir |

Exemplo de cadastro:

```
curl -i -X POST http://localhost:8080/bunnies -H "Content-Type: application/json" -d '{"nome":"Alicia","apelido":"alicia06","email":"alicia@mail.com","bio":"oi","cor":"Azul","bias":"Haerin","album":"Get Up","musica":"Ditto"}'
```

## Como executar

São dois servidores, cada um em um terminal.

**1. Back-end** (porta 8080):

```
cd backend
./mvnw spring-boot:run
```

**2. Front-end** (porta 8000):

```
cd frontend
python3 -m http.server 8000
```

**3.** Abra o site em `http://localhost:8000`.

No arquivo `frontend/script.js`, a constante `API_URL` deve apontar para o endereço do back-end (por exemplo, `http://localhost:8080/bunnies`). No GitHub Codespaces, use o endereço público da porta 8080 e deixe a visibilidade da porta como **Public**.

## Console do H2

Com o back-end rodando, acesse `/h2-console` na porta 8080 e conecte com:

- **JDBC URL:** `jdbc:h2:file:./dados/bunnies`
- **User Name:** `sa`
- **Password:** (vazio)

Para ver os cadastros: `SELECT * FROM BUNNY`

## Observação

O projeto usa o Spring Boot 4, que separou o console do H2 em um módulo próprio. Por isso o `pom.xml` inclui também a dependência `spring-boot-h2console`.
