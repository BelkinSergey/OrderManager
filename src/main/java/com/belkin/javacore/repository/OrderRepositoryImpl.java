package com.belkin.javacore.repository;

import com.belkin.javacore.model.Order;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class OrderRepositoryImpl implements OrderRepository {

    private final Map<Integer, Order> orders = new HashMap<>();
    int count = 0;

    @Override
    public int saveOrder(Order order) {
        int id = generateId();
        order.setId(id);
        orders.put(id, order);
        return id;
    }

    @Override
    public Optional<Order> getOrderById(int id) {
        return Optional.ofNullable(orders.get(id));
    }

    private int generateId() {
        return ++count;
    }
}
