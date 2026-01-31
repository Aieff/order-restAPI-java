package com.example.orderservice.event;

import java.math.BigDecimal;

public class OrderCreatedEvent {

    private Long orderId;
    private BigDecimal totalAmount;

    // construtor vazio (OBRIGATÓRIO)
    public OrderCreatedEvent() {
    }

    public OrderCreatedEvent(Long orderId, BigDecimal totalAmount) {
        this.orderId = orderId;
        this.totalAmount = totalAmount;
    }

    public Long getOrderId() {
        return orderId;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }
}
