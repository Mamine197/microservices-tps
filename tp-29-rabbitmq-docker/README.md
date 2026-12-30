# TP 29 : RabbitMQ (Management) avec Docker + Exchange/Queue/Binding + Publish/Consume

- Démarrer RabbitMQ : `docker compose up -d`
- Console Management : `http://localhost:15672` (`guest` / `guest`)
- Port AMQP : `5672`
- Étapes : créer un Exchange (`demo.exchange`, type `direct`), créer une Queue (`demo.queue`), configurer le Binding (`demo.routingKey`), publier un message et le consommer depuis l'interface Management.
