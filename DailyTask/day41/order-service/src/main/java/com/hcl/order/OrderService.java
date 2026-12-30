package com.hcl.order;

public class OrderService {

    private final OrderRepository orderRepository;
    private final NotificationSender notificationSender;

    public OrderService(
            OrderRepository orderRepository,
            NotificationSender notificationSender) {

        this.orderRepository = orderRepository;
        this.notificationSender = notificationSender;
    }

    public Order createOrder(String customerName, double amount) {

        if (customerName == null || customerName.isBlank()) {
            throw new IllegalArgumentException(
                "Customer name is required"
            );
        }

        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException(
                "Order amount must be positive and finite"
            );
        }

        Order order = new Order(null, customerName, amount);

        Order savedOrder = orderRepository.save(order);

        notificationSender.sendConfirmation(savedOrder);

        return savedOrder;
    }

    public Order getOrder(Long id) {

        return orderRepository.findById(id)
                .orElseThrow(() ->
                    new IllegalArgumentException("Order not found")
                );
    }
}