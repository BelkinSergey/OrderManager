package com.belkin.javacore.service;

import com.belkin.javacore.exception.NotFoundException;
import com.belkin.javacore.exception.ValidationException;
import com.belkin.javacore.model.Order;
import com.belkin.javacore.repository.OrderRepository;

public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public String processOrder(Order order) {
        if (order == null) {
            throw new ValidationException("Order processing failed: order is null");
        }
        if (orderRepository.saveOrder(order) > 0) {
            return "Order processed successfully";
        }
        throw new ValidationException("Order processing failed");
    }

    public double calculateTotal(int id) {
        Order order = orderRepository.getOrderById(id)
                .orElseThrow(() -> new NotFoundException("Заказа не существует!"));
        if (order.getQuantity() == 0 || order.getUnitPrice() == 0.0) {
            return 0.0;
        }
        return order.getTotalPrice();
    }
}

