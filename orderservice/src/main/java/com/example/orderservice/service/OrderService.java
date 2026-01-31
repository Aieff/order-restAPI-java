package com.example.orderservice.service;

import com.example.orderservice.config.RabbitMQConfig;
import com.example.orderservice.domain.Order;
import com.example.orderservice.event.OrderCreatedEvent;
import com.example.orderservice.repository.OrderRepository;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final RabbitTemplate rabbitTemplate;

    public OrderService(OrderRepository orderRepository, RabbitTemplate rabbitTemplate) {
        this.orderRepository = orderRepository;
        this.rabbitTemplate = rabbitTemplate;
    }

    public Order createOrder(String customerName, BigDecimal totalAmount) {

        // 1️⃣ Criar entidade Order
        Order order = new Order();
        order.setCustomerName(customerName);
        order.setTotalAmount(totalAmount);

        // 2️⃣ Salvar no banco
        Order savedOrder = orderRepository.save(order);

        // 3️⃣ Criar evento
        OrderCreatedEvent event = new OrderCreatedEvent(
                savedOrder.getId(),
                savedOrder.getTotalAmount()
        );

        // 4️⃣ Publicar evento no RabbitMQ (FORMA CORRETA)
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.ORDER_CREATED_EXCHANGE,
                RabbitMQConfig.ORDER_CREATED_ROUTING_KEY,
                event
        );

        // 5️⃣ Retornar pedido salvo
        return savedOrder;
    }
}
