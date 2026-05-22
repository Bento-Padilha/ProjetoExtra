# Biblioteca CRUD com Integração

Projeto Java desenvolvido para o desafio extra, com CRUD completo de duas entidades relacionadas, conexão com banco MySQL e consumo de API externa.

## Tema do projeto

Sistema simples de biblioteca.

## Entidades

- Autor
- Livro

Relacionamento: um autor pode ter vários livros, e cada livro pertence a um autor.

## Tecnologias usadas

- Java 17
- Maven
- MySQL
- JDBC
- dotenv-java
- Gson
- API ViaCEP

## Funcionalidades

- Cadastrar autor
- Listar autores
- Atualizar autor
- Excluir autor
- Cadastrar livro
- Listar livros
- Atualizar livro
- Excluir livro
- Buscar endereço por CEP usando a API ViaCEP

## Como rodar o projeto

1. Clone o repositório.

```bash
git clone LINK_DO_SEU_REPOSITORIO
cd biblioteca-crud
```

2. Crie o banco no MySQL usando o arquivo:

```bash
database.sql
```

3. Copie o arquivo `.env.example` e renomeie para `.env`.

4. Configure seus dados do banco no arquivo `.env`.

```env
DB_HOST=localhost
DB_PORT=3306
DB_NAME=biblioteca_db
DB_USER=root
DB_PASSWORD=sua_senha
```

5. Execute o projeto:

```bash
mvn clean compile exec:java
```

## API externa utilizada

ViaCEP:

```text
https://viacep.com.br/ws/{cep}/json/
```

Ela é usada para consultar endereço a partir de um CEP informado pelo usuário.
