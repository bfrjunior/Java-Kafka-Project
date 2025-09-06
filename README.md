# Java Kafka Project

Projeto de exemplo demonstrando comunicação entre microserviços usando Apache Kafka com Spring Boot.

## Estrutura do Projeto

```
java-kafka/
├── pub/          # Producer - Publica mensagens no Kafka
├── sub/          # Consumer - Consome mensagens do Kafka
├── docker-compose.yml
├── start-kafka.bat
└── stop-kafka.bat
```

## Tecnologias

- **Java 17+**
- **Spring Boot 3.x**
- **Apache Kafka**
- **Docker & Docker Compose**
- **Maven**

## Como Executar

### 1. Iniciar o Kafka
```bash
start-kafka.bat
```

### 2. Iniciar as Aplicações

**Producer (pub):**
```bash
cd pub
mvn spring-boot:run
```

**Consumer (sub):**
```bash
cd sub
mvn spring-boot:run
```

## Endpoints

### Producer (porta 8081)
- `POST /publish/text` - Envia mensagem JSON para o Kafka

### Exemplo de uso:
```bash
curl -d "{\"key1\":\"value1\", \"key2\":\"value\"}" -H "Content-Type: application/json" -X POST http://localhost:8081/publish/text
```

## Configurações

### Kafka
- **Broker**: localhost:29092
- **Tópico**: MY.TEST.TOPIC.1
- **Grupo Consumer**: my-group-id

### Portas
- **Producer**: 8081
- **Consumer**: 8082
- **Kafka**: 29092
- **Kafka UI**: 8080

## Monitoramento

Acesse o Kafka UI em: http://localhost:8080

## Parar o Ambiente

```bash
stop-kafka.bat
```

## Arquitetura

1. **Producer (pub)** recebe requisições HTTP e publica no Kafka
2. **Consumer (sub)** escuta o tópico e processa as mensagens
3. **Kafka** gerencia a fila de mensagens entre os serviços