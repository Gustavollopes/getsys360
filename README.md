# 🎓 GestSys360 - Sistema de Gestão de Instituições de Ensino

[![Java](https://img.shields.io/badge/Java-17-blue.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.1.0-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![Maven](https://img.shields.io/badge/Maven-3.8.6-orange.svg)](https://maven.apache.org/)
[![License](https://img.shields.io/badge/license-MIT-lightgrey.svg)](LICENSE)

> Projeto acadêmico com fins didáticos, demonstrando a aplicação dos **fundamentos do Java moderno (Java 17)** em conjunto com o **Spring Boot 3**, utilizando o **Maven** como sistema de build. O sistema simula a gestão de instituições de ensino, abordando práticas essenciais de desenvolvimento backend moderno.

---
## 📚 Visão Geral

Este sistema tem como objetivo simular a operação de uma instituição de ensino, permitindo a gestão de:

* Alunos
* Professores
* Cursos
* Matrículas
* Disciplinas
* Notas
* Calendário acadêmico

Cada domínio funcional é implementado como um microserviço independente, seguindo os princípios de responsabilidade única, desacoplamento e comunicação via REST (com suporte a mensageria futura via Kafka).

---


## 🧠 Estudo dos Fundamentos de POO e SOLID

Este projeto é um excelente ambiente para aplicar e aprofundar os conceitos de **Programação Orientada a Objetos (POO)** e os princípios **SOLID**. Cada microserviço, e suas respectivas classes e interfaces, foram projetados com esses fundamentos em mente.

### 📜 Programação Orientada a Objetos (POO)

- **Abstração:** Cada microserviço representa uma abstração de um domínio de negócio (ex: `aluno-service` abstrai o conceito de aluno e suas operações). As classes internas, como `Aluno` e `Curso`, são abstrações de entidades do mundo real.
- **Encapsulamento:** As classes do projeto protegem seus dados internos (`private` fields) e expõem apenas métodos públicos (`getters` e `setters`) para manipulação controlada, garantindo a integridade dos objetos.
- **Herança:** O uso de classes base e interfaces pode ser explorado para reutilizar comportamentos e estruturas comuns entre entidades (ex: uma classe base `Pessoa` com subclasses `Aluno` e `Professor`).
- **Polimorfismo:** Interfaces e herança permitem que objetos de diferentes classes sejam tratados de maneira uniforme. Por exemplo, um `List<Pessoa>` poderia conter instâncias de `Aluno` e `Professor`. O Spring também faz uso pesado de polimorfismo em sua injeção de dependências.

### 🛡️ Princípios SOLID

- **S - Single Responsibility Principle (Princípio da Responsabilidade Única):** Cada classe e microserviço tem apenas uma razão para mudar. Por exemplo, o `aluno-service` se preocupa apenas com a lógica de negócio de alunos, enquanto o `auth-service` lida somente com a autenticação e autorização.
- **O - Open/Closed Principle (Princípio Aberto/Fechado):** As entidades de software (classes, módulos, etc.) devem ser abertas para extensão, mas fechadas para modificação. Isso é alcançado por meio do uso de interfaces e abstrações, permitindo adicionar novas funcionalidades sem alterar o código existente.
- **L - Liskov Substitution Principle (Princípio da Substituição de Liskov):** Objetos de um supertipo podem ser substituídos por objetos de um subtipo sem quebrar a aplicação. Este projeto adere a esse princípio naturalmente, pois as APIs (endpoints) se comunicam com abstrações de serviço, não com implementações concretas.
- **I - Interface Segregation Principle (Princípio da Segregação de Interfaces):** É preferível ter muitas interfaces específicas e pequenas do que uma única interface grande e "inchada". Cada **Feign Client** e interface de serviço no projeto é um bom exemplo, expondo apenas os métodos necessários para uma comunicação ou funcionalidade específica.
- **D - Dependency Inversion Principle (Princípio da Inversão de Dependência):** Módulos de alto nível não devem depender de módulos de baixo nível. Ambos devem depender de abstrações. O uso de **Injeção de Dependências do Spring** e **Interfaces** (como `AlunoService` ou `AlunoRepository`) ilustra perfeitamente este princípio, onde o código do controlador depende de uma abstração, não de uma implementação concreta.

---



## 🧠 Objetivos de Aprendizado

* Compreensão dos fundamentos de Java (OOP, Streams, Records, etc.)
* Introdução à arquitetura Spring (IoC, DI, REST, JPA, Beans)
* Estruturação de projetos Maven
* Mapeamento Objeto-Relacional com Spring Data JPA
* Práticas de versionamento e organização de código
* Testes básicos com Spring Boot Test
* Boas práticas de organização RESTful e DTOs

---

## 🏗️ Arquitetura do Projeto

O modelo é consistente em todos os serviços, facilitando a navegação e a padronização do código.

-----

### 📂 Estrutura de Pastas do Projeto `GestSys360`

O projeto principal (`gestsys360/`) contém as pastas de cada microserviço e um módulo compartilhado (`common-lib`). Cada microserviço segue uma estrutura interna padronizada.


```
gestsys360/
├── api-gateway/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/gestsys360/apigateway/
│   │   │   │   ├── config/                     # Configurações de segurança e roteamento
│   │   │   │   └── ApiGatewayApplication.java  # Classe principal
│   │   │   └── resources/
│   │   │       ├── application.yml
│   │   │       └── bootstrap.yml
│   │   └── test/
│   │       └── java/com/gestsys360/apigateway/
│   └── pom.xml
│
├── auth-service/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/gestsys360/auth/
│   │   │   │   ├── controller/             # Endpoints REST para autenticação e registro
│   │   │   │   ├── model/                  # Entidades JPA (User, Role)
│   │   │   │   ├── repository/             # Acesso a dados (UserRepository)
│   │   │   │   ├── service/                # Lógica de negócio (AuthService, JwtService)
│   │   │   │   ├── config/                 # Configurações de segurança (SecurityConfig)
│   │   │   │   └── AuthApplication.java
│   │   │   └── resources/
│   │   │       └── application.yml
│   │   └── test/
│   │       └── java/com/gestsys360/auth/
│   └── pom.xml
│
├── aluno-service/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/gestsys360/aluno/
│   │   │   │   ├── controller/             # AlunoController
│   │   │   │   ├── dto/                    # AlunoDTO, AlunoRequest, AlunoResponse
│   │   │   │   ├── model/                  # Aluno.java
│   │   │   │   ├── repository/             # AlunoRepository
│   │   │   │   ├── service/                # AlunoService
│   │   │   │   └── AlunoApplication.java
│   │   │   └── resources/
│   │   │       └── application.yml
│   │   └── test/
│   │       └── java/com/gestsys360/aluno/
│   └── pom.xml
│
├── professor-service/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/gestsys360/professor/
│   │   │   │   ├── controller/             # ProfessorController
│   │   │   │   ├── dto/                    # ProfessorDTO, ProfessorRequest, etc.
│   │   │   │   ├── model/                  # Professor.java
│   │   │   │   ├── repository/             # ProfessorRepository
│   │   │   │   ├── service/                # ProfessorService
│   │   │   │   └── ProfessorApplication.java
│   │   │   └── resources/
│   │   │       └── application.yml
│   │   └── test/
│   │       └── java/com/gestsys360/professor/
│   └── pom.xml
│
├── curso-service/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/gestsys360/curso/
│   │   │   │   ├── controller/             # CursoController
│   │   │   │   ├── dto/                    # CursoDTO, CursoRequest, etc.
│   │   │   │   ├── model/                  # Curso.java
│   │   │   │   ├── repository/             # CursoRepository
│   │   │   │   ├── service/                # CursoService
│   │   │   │   └── CursoApplication.java
│   │   │   └── resources/
│   │   │       └── application.yml
│   │   └── test/
│   │       └── java/com/gestsys360/curso/
│   └── pom.xml
│
├── matricula-service/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/gestsys360/matricula/
│   │   │   │   ├── controller/
│   │   │   │   ├── dto/
│   │   │   │   ├── feignclient/            # Feign Clients para chamar outros serviços
│   │   │   │   ├── model/
│   │   │   │   ├── repository/
│   │   │   │   ├── service/
│   │   │   │   └── MatriculaApplication.java
│   │   │   └── resources/
│   │   │       └── application.yml
│   │   └── test/
│   │       └── java/com/gestsys360/matricula/
│   └── pom.xml
│
├── nota-service/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/gestsys360/nota/
│   │   │   │   ├── controller/
│   │   │   │   ├── dto/
│   │   │   │   ├── feignclient/
│   │   │   │   ├── model/
│   │   │   │   ├── repository/
│   │   │   │   ├── service/
│   │   │   │   └── NotaApplication.java
│   │   │   └── resources/
│   │   │       └── application.yml
│   │   └── test/
│   │       └── java/com/gestsys360/nota/
│   └── pom.xml
│
├── eureka-server/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/gestsys360/eureka/
│   │   │   │   └── EurekaServerApplication.java
│   │   │   └── resources/
│   │   │       └── application.yml
│   │   └── test/
│   │       └── java/com/gestsys360/eureka/
│   └── pom.xml
│
└── common-lib/                 # Módulo Maven com classes e interfaces compartilhadas
├── src/
│   ├── main/
│   │   ├── java/com/gestsys360/common/
│   │   │   ├── dto/                # DTOs compartilhados entre microserviços
│   │   │   ├── exceptions/         # Exceções globais
│   │   │   └── utils/              # Classes utilitárias
│   │   └── resources/
│   └── test/
└── pom.xml

```

---


## 🧱 Arquitetura de Microserviços

### 🔗 Comunicação entre serviços

- **🌐 RESTful HTTP** (via OpenFeign)
- **🛡️ Segurança** com Spring Security + JWT
- **🐰 Mensageria** (futura implementação) com RabbitMQ ou Apache Kafka

### 🔍 Observabilidade

- Spring Boot Actuator, Sleuth, Zipkin, Prometheus e Grafana

### 📦 Serviços

| Microserviço | Descrição | Porta Padrão |
| :--- | :--- | :--- |
| `eureka-server` | Service Discovery com Spring Cloud Netflix | 8761 |
| `api-gateway` | Roteamento, balanceamento e segurança | 8080 |
| `aluno-service` | CRUD de alunos | 8081 |
| `professor-service` | CRUD de professores | 8082 |
| `curso-service` | CRUD de cursos e disciplinas | 8083 |
| `matricula-service` | Matrícula de alunos em cursos e disciplinas | 8084 |
| `nota-service` | Lançamento e consulta de notas | 8085 |
| `auth-service` | Registro e autenticação de usuários via JWT | 8086 |

---



---



## 🚀 Tecnologias e Ferramentas Utilizadas

* **Java 17 (LTS)**
* **Spring Boot 3.x**
    * Spring Web
    * Spring Data JPA
    * Spring Boot DevTools
    * Spring Boot Validation
* **Maven 3.8+**
* **Hibernate ORM**
* **H2 Database (ambiente de dev e testes)**
* **Lombok**
* **ModelMapper (para DTOs)**
* **JUnit 5 + Spring Boot Test**

---

## 🧩 Dependências Comuns em cada microserviço (pom.xml)

```xml
<dependencies>
  <dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
  </dependency>
  <dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-jpa</artifactId>
  </dependency>
  <dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-validation</artifactId>
  </dependency>

  <dependency>
    <groupId>org.projectlombok</groupId>
    <artifactId>lombok</artifactId>
    <scope>provided</scope>
  </dependency>

  <dependency>
    <groupId>org.springframework.cloud</groupId>
    <artifactId>spring-cloud-starter-netflix-eureka-client</artifactId>
  </dependency>
  <dependency>
    <groupId>org.springframework.cloud</groupId>
    <artifactId>spring-cloud-starter-openfeign</artifactId>
  </dependency>

  <dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-security</artifactId>
  </dependency>
  <dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt</artifactId>
    <version>0.9.1</version>
  </dependency>

  <dependency>
    <groupId>org.postgresql</groupId>
    <artifactId>postgresql</artifactId>
  </dependency>

  <dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-test</artifactId>
    <scope>test</scope>
  </dependency>
</dependencies>
```

---

## 📚 Funcionalidades do Sistema

* Cadastro e gerenciamento de:

    * Alunos
    * Professores
    * Cursos
    * Matrículas
    * Disciplinas
* Relacionamentos:

    * Um curso pode ter várias disciplinas
    * Alunos podem se matricular em vários cursos
    * Professores podem lecionar várias disciplinas

---

## 🔧 Como Executar o Projeto

### Pré-requisitos

* [Java 17+](https://adoptium.net/en-GB/temurin/releases/)
* [Maven 3.8+](https://maven.apache.org/install.html)
* IDE recomendada: [IntelliJ IDEA](https://www.jetbrains.com/idea/) ou [Eclipse](https://www.eclipse.org/)

### Passos

```bash
# 1. Clone o repositório
git clone https://github.com/seuusuario/edu-management-system.git

# 2. Acesse a pasta do projeto
cd edu-management-system

# 3. Compile e rode o projeto com Maven
./mvnw spring-boot:run
```

> A aplicação será iniciada em `http://localhost:8080`.

---

## 🧪 Testes

O projeto inclui testes unitários e de integração básicos com JUnit 5 e Spring Boot Test.


* Testes: Cada microserviço contém testes unitários (JUnit 5) para a lógica de negócio e testes de integração para as camadas de API e repositório.

* DTO Pattern: Usado para separar a representação interna dos dados (entidades JPA) da exposição da API.

* Validação: Uso de javax.validation para garantir a integridade dos dados de entrada.

* Estrutura de Camadas: Organização clara em controller, service, repository e model.

* Injeção de Dependências: Uso massivo de @Autowired e injeção via construtor, uma das features mais importantes do Spring.


Para executar os testes:

```bash
./mvnw test
```

---

## 🔍 Exemplos de Endpoints

| Método | Endpoint           | Descrição                   |
| ------ | ------------------ | --------------------------- |
| GET    | `/api/alunos`      | Lista todos os alunos       |
| POST   | `/api/professores` | Cria um novo professor      |
| GET    | `/api/cursos/{id}` | Detalha um curso específico |
| POST   | `/api/matriculas`  | Matricula um aluno          |

---

## 📁 Profiles de Execução

* **dev**: Usa H2 in-memory DB com console web (`/h2-console`)
* **prod**: Pode ser configurado com PostgreSQL/MySQL futuramente

Para mudar o profile:

```bash
# application-dev.yml ou application-prod.yml
spring.profiles.active=dev
```

---

## 📘 Boas Práticas Adotadas

* Padrão DTO para exposição de dados
* Validações com `javax.validation`
* Separação de camadas (Controller → Service → Repository)
* Uso de `@Service`, `@RestController`, `@Repository`
* Injeção de dependências com `@Autowired` (ou via construtor)
* Retorno de respostas consistentes com `ResponseEntity<>`

---

## 🛠️ Possíveis Extensões Futuras

* Autenticação com Spring Security + JWT
* Integração com banco de dados PostgreSQL
* Upload de arquivos (boletins, históricos)
* Frontend com React ou Angular
* Documentação com Swagger/OpenAPI

---

## 📄 Licença

Este projeto está licenciado sob os termos da [Licença MIT](LICENSE).

---


## ❓ Sugestôes
(Para sugestões, mantenha o formao padrão)

* Nome:
* Data:
* Sugestão:
* Como implementar:

---


## 🤝 Contribuições

Pull requests são bem-vindos. Para contribuições maiores, abra uma *issue* para discutir o que você gostaria de alterar.

---

## 👨‍💻 Autores

* GitHub: @seuusuario
* LinkedIn: linkedin.com/in/seuusuario

* GitHub: @seuusuario
* LinkedIn: linkedin.com/in/seuusuario

* GitHub: @seuusuario
* LinkedIn: linkedin.com/in/seuusuario

* GitHub: [@EinsteinAyres](https://github.com/seuusuario)
* LinkedIn: [linkedin.com/in/einsteinayres](https://linkedin.com/in/seuusuario)

---
