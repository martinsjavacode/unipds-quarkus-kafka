# Microservices com Quarkus e Kafka

Este projeto implementa uma arquitetura de microserviços usando Quarkus e Apache Kafka para comunicação assíncrona entre os serviços.

## Serviços

- **Orders**: Gerenciamento de pedidos e itens do menu
- **Payments**: Processamento de pagamentos
- **Invoice**: Geração de faturas baseada em pagamentos confirmados

## Tecnologias

- Quarkus Framework
- Apache Kafka
- PostgreSQL
- Docker & Docker Compose

## Como executar

```bash
# Iniciar Kafka
docker-compose up -d

# Executar cada serviço
cd orders && ./mvnw quarkus:dev
cd payments && ./mvnw quarkus:dev  
cd invoice && ./mvnw quarkus:dev
```

## Arquitetura

Os serviços se comunicam através de eventos Kafka:
1. Orders → Payments (novo pedido)
2. Payments → Invoice (pagamento confirmado)
3. Payments → Orders (status do pagamento)
