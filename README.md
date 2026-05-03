# 🏋️ Academia Digital API

Projeto de API REST desenvolvido com **Spring Boot**, **JPA** e **PostgreSQL**, com foco no gerenciamento de alunos de uma academia.

---

## 🚀 Tecnologias utilizadas

- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- Lombok

---

## 📌 Objetivo do projeto

Criar uma API para gerenciamento de alunos em uma academia, aplicando conceitos de:

- CRUD completo (Create, Read, Update, Delete)
- Persistência de dados com JPA/Hibernate
- Integração com banco de dados PostgreSQL
- Arquitetura em camadas (Controller, Service, Repository)

---

## ⚙️ Configuração do banco de dados

Configure o arquivo `application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/academia
    username: postgres
    password: 123456

  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
    properties:
      hibernate:
        format_sql: true
