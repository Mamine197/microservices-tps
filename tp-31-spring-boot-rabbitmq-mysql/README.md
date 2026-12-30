# TP 31 : Microservices Spring Boot avec RabbitMQ (messagerie JSON + persistance MySQL)

- Producteur REST : `POST /api/orders` publie un JSON via `Jackson2JsonMessageConverter`.
- Consommateur `@RabbitListener(queues = "orders.queue")` persiste `OrderEvent` dans MySQL (`ordersdb`).
