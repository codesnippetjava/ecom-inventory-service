package org.codesnippet.ecominventoryservice.listener;

import org.codesnippet.ecominventoryservice.model.OrderCreatedEvent;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class OrderCreatedListener {
    @RabbitListener(queues = "inventory.queue")
    public void handleOrderCreatedEvent(OrderCreatedEvent event) {
        System.out.println("Received Order Created Event: " + event);
    }
}
