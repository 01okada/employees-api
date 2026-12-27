# Employees API

API REST desenvolvida em **Java** e **Spring Boot** para gerenciamento de colaboradores (Employees), estruturada em camadas, com persistência via **Spring Data JPA**, segurança com **Spring Security** e documentação interativa com **Swagger/OpenAPI**.

## Funcionalidades

* Cadastro, listagem, busca por ID, atualização e remoção de colaboradores (CRUD completo).
* Separação de responsabilidades entre camada web (`controller`), regras de negócio (`service`), acesso a dados (`dao`), entidades (`entity`) e objetos de entrada (`request`).
* Controle de acesso e autenticação configurados via `SecurityConfig`.
* Documentação interativa dos endpoints via `SwaggerConfig`.

## Stack principal

* **Linguagem:** Java
* **Framework:** Spring Boot
* **Persistência:** Spring Data JPA (`JpaRepository`)
* **Segurança:** Spring Security
* **Documentação:** SpringDoc OpenAPI / Swagger UI
* **Build:** Maven

## Estrutura do projeto

```text
src/
 ├── main/
 │    ├── java/com/github/_okada/employees/
 │    │    ├── controller/
 │    │    │    └── EmployeeRestController.java
 │    │    ├── dao/
 │    │    │    └── EmployeeRepository.java
 │    │    ├── entity/
 │    │    │    └── Employee.java
 │    │    ├── request/
 │    │    │    └── EmployeeRequest.java
 │    │    ├── security/
 │    │    │    ├── SecurityConfig.java
 │    │    │    └── SwaggerConfig.java
 │    │    ├── service/
 │    │    │    ├── EmployeeService.java
 │    │    │    └── EmployeeServiceImpl.java
 │    │    └── EmployeesApplication.java
 │    └── resources/
 └── test/
      └── java/com/github/_okada/employees/
