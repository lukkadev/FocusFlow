# 🚀 FocusFlow Todo API

> API REST de gerenciamento de tarefas com sistema visual baseado em cores pensado para reduzir sobrecarga cognitiva e melhorar organização visual.

![Java](https://img.shields.io/badge/Java-21-007396?logo=openjdk\&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.4-6DB33F?logo=spring\&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-3.9-C71A36?logo=apachemaven\&logoColor=white)
![License](https://img.shields.io/badge/license-MIT-blue.svg)

---

## 💡 Sobre o projeto

O FocusFlow nasceu da ideia de que sistemas de produtividade normalmente tratam cores apenas como estética.

Aqui, as cores fazem parte do domínio da aplicação.

Cada tarefa possui:

* prioridade
* categoria
* significado visual
* propósito contextual

O backend centraliza toda a lógica visual através de enums ricos, garantindo consistência entre frontend, mobile e dashboards.

---

## ✨ Principais funcionalidades

* CRUD completo de tarefas
* Sistema visual baseado em cores
* Filtros por:

  * prioridade
  * categoria
  * status
  * cor
* Busca por palavra-chave
* Estatísticas agregadas
* Agrupamento por cor (kanban-ready)
* Paginação e ordenação
* Swagger/OpenAPI
* Tratamento global de exceções
* Validação de payloads

---

## 🧠 Sistema de cores

O núcleo do projeto.

A paleta foi pensada para criar reconhecimento visual rápido sem excesso de opções.

| Cor         | Contexto  |
| ----------- | --------- |
| 🔴 Vermelho | Urgência  |
| 🟠 Laranja  | Alerta    |
| 🟡 Amarelo  | Atenção   |
| 🟢 Verde    | Concluído |
| 🔵 Azul     | Estudo    |
| 🟣 Roxo     | Ideias    |
| 🩷 Rosa     | Pessoal   |
| ⚪ Cinza     | Backlog   |

O objetivo não é apenas “decorar tarefas”, mas reduzir esforço cognitivo em listas extensas.

---

## 🏗️ Arquitetura

Estrutura baseada em separação clara de responsabilidades:

```text id="x2v9na"
Controller → entrada HTTP e validações
Service    → regras de negócio
Repository → acesso a dados
Entity/DTO → modelagem da aplicação
```

### Estrutura do projeto

```text id="p58ny3"
src/main/java/com/focusflow/todoapi/
├── controller/
├── service/
├── repository/
├── domain/
├── dto/
├── exception/
└── config/
```

---

## ⚙️ Stack utilizada

| Camada       | Tecnologia        |
| ------------ | ----------------- |
| Linguagem    | Java 21           |
| Framework    | Spring Boot 3.4   |
| Persistência | Spring Data JPA   |
| ORM          | Hibernate         |
| Banco        | H2                |
| Documentação | Swagger / OpenAPI |
| Build Tool   | Maven             |

---

## 🚀 Como executar

### Pré-requisitos

* Java 21
* Maven 3.9+

### Rodando o projeto

```bash id="hjlwmr"
mvn spring-boot:run
```

API disponível em:

```text id="4n2nmj"
http://localhost:8080
```

---

## 📌 Endpoints principais

| Método | Endpoint                      | Descrição           |
| ------ | ----------------------------- | ------------------- |
| POST   | `/api/v1/tasks`               | Criar tarefa        |
| GET    | `/api/v1/tasks`               | Listar tarefas      |
| GET    | `/api/v1/tasks/{id}`          | Buscar por ID       |
| PUT    | `/api/v1/tasks/{id}`          | Atualizar           |
| DELETE | `/api/v1/tasks/{id}`          | Remover             |
| PATCH  | `/api/v1/tasks/{id}/complete` | Concluir tarefa     |
| GET    | `/api/v1/tasks/stats`         | Estatísticas        |
| GET    | `/api/v1/tasks/groups/color`  | Agrupamento por cor |

---

## 🧪 Swagger

Após iniciar a aplicação:

```text id="yjxj2q"
http://localhost:8080/swagger-ui.html
```

---

## 📊 Diferenciais técnicos

* Enum rico com metadados visuais
* DTOs imutáveis usando `record`
* Contrato de paginação customizado
* Tratamento global de exceções
* Separação entre domínio e transporte
* Backend como fonte única da verdade visual

---

## 🔮 Possíveis evoluções

* autenticação JWT
* PostgreSQL
* Docker
* deploy cloud
* frontend React
* WebSocket para atualização em tempo real
* métricas e observabilidade