
# Masyaf

Gerenciador de biblioteca pessoal desenvolvido em Java, com
persistência de dados em MySQL por meio da API JDBC.

## Sobre o projeto

Masyaf é um projeto de desenvolvimento de software destinado
à organização e ao gerenciamento de acervos bibliográficos
pessoais.

Seu nome é inspirado na biblioteca de Masyaf, apresentada
em Assassin's Creed: Revelations, simbolizando a preservação
do conhecimento e de sua história.

## Tecnologias

- Java 25
- Apache Maven
- MySQL
- JDBC
- JUnit
- Jupyter Notebook
- Git

## Estado atual

Versão: 0.1.0-SNAPSHOT

O projeto encontra-se em desenvolvimento inicial.

## Configuração do ambiente

A conexão com o banco de dados utiliza as seguintes
variáveis de ambiente:

- BIBLIOTECA_DB_URL
- BIBLIOTECA_DB_USER
- BIBLIOTECA_DB_PASSWORD

As credenciais devem ser definidas no ambiente local.

## Compilação e testes

    mvn clean compile

    mvn test

## Estrutura do projeto

    Masyaf/
    ├── notebooks/
    ├── src/
    │   ├── main/
    │   │   └── java/br/com/biblioteca/
    │   │       ├── App.java
    │   │       └── connection/
    │   │           └── ConnectionFactory.java
    │   └── test/
    ├── .gitignore
    ├── pom.xml
    └── README.md

## Documentação e estudos

O diretório notebooks contém estudos e experimentações
realizados durante o desenvolvimento do projeto.

## Autora

GitHub: https://github.com/doffysmile
