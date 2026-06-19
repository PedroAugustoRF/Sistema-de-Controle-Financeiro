# Sistema de Controle Financeiro

Sistema de controle de lançamentos financeiros desenvolvido em Java utilizando JDBC e o padrão DAO.

O projeto foi criado com foco em organização em camadas, manipulação de banco de dados e aplicação de conceitos de Programação Orientada a Objetos.

## Funcionalidades

* Cadastro de lançamentos financeiros
* Atualização de registros
* Exclusão de lançamentos
* Busca por ID
* Listagem de lançamentos
* Relatórios por período
* Controle de tipos de movimentação
* Cálculo de gastos totais

## Tecnologias utilizadas

* Java
* JDBC
* MySQL
* Programação Orientada a Objetos
* DAO Pattern

## Estrutura do projeto

```text
src/
├── application
├── db
├── model
│   ├── dao
│   ├── entities
│   └── enumeration
```

## Banco de dados

O projeto acompanha o arquivo `database.sql` com a estrutura completa do banco.

### Configuração

1. Crie um banco MySQL
2. Execute o script `database.sql`
3. Configure o arquivo `db.properties`

Exemplo:

```properties
user=SEU_USUARIO
password=SUA_SENHA
dburl=jdbc:mysql://localhost:3306/lancamento
useSSL=false
```

## Como executar

1. Clone o repositório
2. Configure o banco de dados
3. Importe o projeto na IDE
4. Execute a classe principal

## Conceitos aplicados

* Separação em camadas
* Encapsulamento
* Enumerações
* Records no Java
* Tratamento de exceções
* DAO Factory
* Persistência de dados com JDBC

## Objetivo do projeto

O principal objetivo foi praticar conceitos fundamentais de desenvolvimento backend com Java, incluindo persistência de dados, organização de código e modelagem orientada a objetos.

## Autor

Pedro Augusto Ribeiro Ferreira
