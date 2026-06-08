RabbitMQ simple demo (Producer → RabbitMQ → Consumer)

Architecture:

Frontend → Producer API → RabbitMQ → Consumer API

What is included:
- docker-compose.yml (runs 4 services: rabbitmq, producer, consumer, frontend)
- producer: Spring Boot app that exposes POST /messages and publishes to RabbitMQ
- consumer: Spring Boot app that listens to RabbitMQ and exposes GET /messages (in-memory)
- frontend: static page served by nginx to send messages and view received messages

Ports:
- RabbitMQ management: http://localhost:15672 (guest/guest)
- Producer API: http://localhost:8080/messages (POST)
- Consumer API: http://localhost:8081/messages (GET)
- Frontend: http://localhost:3000 (host port 3000)

Run:

1. Build and start everything with Docker Compose (from repository root):

```powershell
docker-compose up --build
```

2. Open the frontend in your browser: http://localhost:3000

3. Use the frontend to send a message. The frontend posts to the producer; the consumer receives it from RabbitMQ.

4. Open the Consumer API directly to verify messages:

```powershell
http://localhost:8081/messages
```

5. RabbitMQ management UI: http://localhost:15672 (user: guest, pass: guest)


Screenshots:
![img_1.png](screenshots/img_1.png)
![img_2.png](screenshots/img_2.png)
![img_3.png](screenshots/img_3.png)
![img_4.png](screenshots/img_4.png)
![img_5.png](screenshots/img_5.png)

