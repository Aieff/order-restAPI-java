# Order Service

Projeto de estudo utilizando Spring Boot, arquitetura em camadas e mensageria com RabbitMQ.

## 🛠 Tecnologias

- **Java 17**
- **Spring Boot**
- **Spring Data JPA**
- **H2 Database**
- **RabbitMQ**
- **Docker**

## 📦 Arquitetura

- **Controller:** Camada de API REST
- **Service:** Regras de negócio
- **Repository:** Persistência de dados
- **Mensageria:** Comunicação assíncrona com RabbitMQ

---

## 🚀 Como rodar o projeto

### 1️⃣ Subir o RabbitMQ com Docker

Execute o comando abaixo para iniciar o container do RabbitMQ:

```bash
docker run -d --name rabbitmq-local -p 5672:5672 -p 15672:15672 rabbitmq:3-management
```

Acessar o painel do RabbitMQ:

URL: http://localhost:15672

Usuário: guest

Senha: guest

### 2️⃣ Rodar a aplicação

```bash
./mvnw spring-boot:run
```

### 📡 Endpoints
Criar pedido
POST /orders

Body (JSON):
```bash
{
  "customerName": "Gabriel",
  "totalAmount": 200.00
}
```

### 🐰 RabbitMQ configuration
Ao criar um pedido, um evento OrderCreatedEvent é publicado e consumido de forma assíncrona.

Configuração,Valor
Exchange,order-created-exchange
Queue,order-created-queue
Routing Key,order-created-routing-key
