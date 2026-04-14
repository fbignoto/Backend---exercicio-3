# Sistema de Gestão de Aquarismo

API REST para gerenciamento de aquarismo ornamental, desenvolvida com Spring Boot e banco de dados H2.

## Pré-requisitos

- Java 21 ([download](https://adoptium.net/))
- Maven (ou usar o `mvnw` incluído no projeto)

## Como executar

### Linux / macOS

```bash
JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64 ./mvnw spring-boot:run
```

### Windows

```cmd
set JAVA_HOME=C:\Program Files\Java\jdk-21
mvnw.cmd spring-boot:run
```

A aplicação sobe na porta **8080**.

## Console do banco H2

O banco H2 roda em memória durante a execução. Para inspecionar os dados acesse:

```
http://localhost:8080/h2-console
```

| Campo    | Valor                  |
|----------|------------------------|
| JDBC URL | `jdbc:h2:mem:aquarismoDB` |
| Username | `sa`                   |
| Password | `123`                  |

> Os dados são populados automaticamente na subida da aplicação e apagados ao encerrar.

## Estrutura do projeto

```
src/main/java/br/edu/uniacademia/aquarismo/
├── AquarismoApplication.java   # Inicialização e carga de dados
├── model/                      # Entidades JPA
│   ├── Tanque.java
│   ├── Peixe.java
│   ├── Reproducao.java
│   ├── Venda.java
│   ├── ParametrosAgua.java
│   └── enm/                    # Enums
│       ├── EStatusPeixe.java
│       ├── ETipoAgua.java
│       └── ESexoPeixe.java
└── repository/                 # Interfaces JpaRepository
    ├── TanqueRepository.java
    ├── PeixeRepository.java
    ├── ReproducaoRepository.java
    ├── VendaRepository.java
    └── ParametrosAguaRepository.java
```

## Tecnologias

| Tecnologia       | Versão  |
|------------------|---------|
| Java             | 21      |
| Spring Boot      | 4.0.5   |
| Spring Data JPA  | —       |
| H2 Database      | —       |
| Lombok           | —       |
