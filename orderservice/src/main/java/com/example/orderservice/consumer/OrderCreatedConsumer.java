package com.example.orderservice.consumer;

import com.example.orderservice.event.OrderCreatedEvent;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class OrderCreatedConsumer {

    @RabbitListener(queues = "order-created-queue")
    public void consume(OrderCreatedEvent event) {
        System.out.println("Pedido recebido via RabbitMQ:");
        System.out.println("Order ID: " + event.getOrderId());
        System.out.println("Total: " + event.getTotalAmount());
    }
}
