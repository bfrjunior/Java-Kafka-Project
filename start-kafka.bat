@echo off
echo Iniciando ambiente Kafka...
docker-compose up -d

echo.
echo Aguardando Kafka inicializar...
timeout /t 10 /nobreak > nul

echo.
echo Criando topico MY.TEST.TOPIC.1...
docker exec kafka kafka-topics --create --topic MY.TEST.TOPIC.1 --bootstrap-server localhost:9092 --partitions 3 --replication-factor 1

echo.
echo Ambiente Kafka iniciado com sucesso!
echo.
echo Servicos disponiveis:
echo - Kafka: localhost:29092
echo - Kafka UI: http://localhost:8080
echo.
pause