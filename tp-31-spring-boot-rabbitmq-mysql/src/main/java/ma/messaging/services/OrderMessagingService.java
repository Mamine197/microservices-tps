package ma.messaging.services;

import ma.messaging.config.RabbitMQConfig;
import ma.messaging.entities.OrderEvent;
import ma.messaging.repositories.OrderEventRepository;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderMessagingService {
    private final RabbitTemplate rabbitTemplate;
    private final OrderEventRepository repository;

    public OrderMessagingService(RabbitTemplate rabbitTemplate, OrderEventRepository repository) {
        this.rabbitTemplate = rabbitTemplate;
        this.repository = repository;
    }

    @PostMapping("/api/orders")
    public String publishOrder(@RequestBody OrderEvent event) {
        rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE, RabbitMQConfig.ROUTING_KEY, event);
        return "Message publié dans RabbitMQ";
    }

    @RabbitListener(queues = RabbitMQConfig.QUEUE)
    public void consumeOrder(OrderEvent event) {
        repository.save(event);
    }
}
