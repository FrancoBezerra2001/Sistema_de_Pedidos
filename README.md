# 🛒 Sistema de Pedidos - Arquitetura de Microsserviços Reativa

Este projeto consiste em uma arquitetura de microsserviços distribuída e orientada a eventos desenvolvida em **Java** com **Spring Boot**. O objetivo principal é simular o fluxo de um sistema de pedidos reativo, utilizando o **Apache Kafka** como broker de mensageria e o **MongoDB** como banco de dados NoSQL para persistência flexível.

O ambiente foi totalmente projetado para rodar de forma isolada na nuvem utilizando o **GitHub Codespaces** e **Docker Compose**.

## 🏗️ Arquitetura e Fluxo de Dados

A arquitetura do sistema é baseada no padrão *Publisher/Subscriber* (Produtor/Consumidor) e funciona da seguinte forma:

1. **`order-service`**: Recebe uma requisição REST (`POST /orders`) com um payload JSON dinâmico representando um novo pedido. Ele atua como **Kafka Producer** e publica o pedido no tópico `pedidos`.
2. **`processing-service`**: Escuta o tópico `pedidos` (**Kafka Consumer**), processa o evento e persiste os dados brutos de forma flexível dentro de uma coleção do **MongoDB**.
3. **`print-service`**: Escuta simultaneamente o mesmo tópico `pedidos` (**Kafka Consumer**), simulando um sistema logístico que formata e imprime os dados do pedido diretamente no console de logs.

## 🛠️ Tecnologias Utilizadas

- **Linguagem:** Java 17
- **Framework Principal:** Spring Boot 3.x
- **Mensageria:** Apache Kafka & Zookeeper
- **Banco de Dados:** MongoDB (NoSQL)
- **Monitoramento:** Spring Boot Actuator
- **Containerização:** Docker & Docker Compose
- **Ambiente de Desenvolvimento:** GitHub Codespaces

## 📁 Estrutura do Monorepo

```text
meu-projeto-pedidos/
├── docker-compose.yml          # Infraestrutura (Kafka, Zookeeper, MongoDB)
Passo 1: Subir a Infraestrutura (Docker)
Abra o terminal principal do seu Codespaces na raiz do projeto e execute o comando abaixo para iniciar o Kafka e o MongoDB em segundo plano:

Bash
docker compose up -d
Passo 2: Inicializar os Microsserviços
Como estamos trabalhando em um Monorepo, abra 3 terminais adicionais no Codespaces e execute cada serviço em seu respectivo terminal:

Terminal 1 (order-service):

Bash
cd order-service && ./mvnw spring-boot:run
Terminal 2 (processing-service):

Bash
cd processing-service && ./mvnw spring-boot:run
Terminal 3 (print-service):

Bash
cd print-service && ./mvnw spring-boot:run
🧪 Como Testar o Fluxo
Com todos os serviços rodando, você pode simular a criação de um pedido disparando um curl diretamente de um terminal do Codespaces:

Bash
curl -X POST http://localhost:8081/orders \
-H "Content-Type: application/json" \
-d '{
  "id": 1050,
  "cliente": "Artur",
  "total": 350.00,
  "itens": ["Tela a Óleo - Abstrato", "Pincéis Variados"],
  "observacao": "Entrega urgente"
}'
O que observar após o disparo:
No terminal do order-service: Você verá a confirmação de recebimento da API HTTP.

No terminal do print-service: Um log formatado aparecerá instantaneamente exibindo os dados do pedido.

No MongoDB (processing-service): O JSON será salvo de forma dinâmica na coleção pedidos dentro do banco pedidos_db, demonstrando o poder do NoSQL em não exigir tabelas ou schemas pré-definidos.

📊 Monitoramento (Spring Boot Actuator)
Cada microsserviço está configurado com o Actuator para expor métricas de saúde e desempenho. Você pode checar o estado deles acessando as seguintes URLs locais (ou mapeadas pelo Codespaces):

Health Check do Produtor: http://localhost:8081/actuator/health

Métricas do Consumidor Mongo: http://localhost:8082/actuator/metrics

Health Check do Consumidor Log: http://localhost:8083/actuator/health



├── order-service/               # Produtor da API de Pedidos (Porta 8081)
├── processing-service/          # Consumidor e Persistência no Mongo (Porta 8082)
└── print-service/               # Consumidor e Impressão de Logs (Porta 8083)
