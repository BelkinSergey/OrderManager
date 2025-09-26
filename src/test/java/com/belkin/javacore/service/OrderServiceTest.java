package com.belkin.javacore.service;

import com.belkin.javacore.exception.NotFoundException;
import com.belkin.javacore.exception.ValidationException;
import com.belkin.javacore.model.Order;
import com.belkin.javacore.repository.OrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class OrderServiceTest {
    private OrderRepository orderRepository;
    private OrderService orderService;

    @BeforeEach
    void setUp() {
        orderRepository = Mockito.mock(OrderRepository.class);
        orderService = new OrderService(orderRepository);
    }

    @Test
    @DisplayName("Должен вернуть сообщение об успехе, при корректном сохранении заказа")
    void shouldReturnSuccessFullMessageWhenOrderSave() {
        Order testOrder = new Order("Car", 3, 200.0);
        when(orderRepository.saveOrder(testOrder)).thenReturn(1);
        String result = orderService.processOrder(testOrder);
        assertEquals("Order processed successfully", result
                , "должен возвращать сообщение об успешном завершении сохранения");
        verify(orderRepository, times(1)).saveOrder(testOrder);
    }

    @Test
    @DisplayName("Должен возвращать сообщение об ошибке, когда репозиторий возвращает 0")
    void shouldReturnFailedMessageWhenWhenOrderSave() {
        Order testOrder = new Order("Doll", 1, 1000.0);
        when(orderRepository.saveOrder(testOrder)).thenReturn(0);
        ValidationException exception = assertThrows(ValidationException.class, () -> {
            orderService.processOrder(testOrder);
        });
        assertEquals("Order processing failed", exception.getMessage()
                , "должен возвращать сообщение об ошибке, когда возвращается 0");
        verify(orderRepository, times(1)).saveOrder(testOrder);
    }

    @Test
    @DisplayName("Должен возвращать сообщение об ошибке, когда передается null")
    void shouldReturnExceptionWhenOrderIsNull() {
        ValidationException exception = assertThrows(ValidationException.class, () -> {
            orderService.processOrder(null);
        });
        assertEquals("Order processing failed: order is null", exception.getMessage());
    }

    @Test
    @DisplayName("Должен возвращать корректное значение стоимости")
    void shouldReturnTotalPriceIsCorrect() {
        Order testOrder = new Order("Apple", 3, 100.0);
        when(orderRepository.getOrderById(1)).thenReturn(Optional.of(testOrder));
        double result = orderService.calculateTotal(1);
        assertEquals(300.0, result, "Должен возвращать корректное значение стоимости");
        verify(orderRepository, times(1)).getOrderById(1);
    }

    @Test
    @DisplayName("Должен возвращать пустой Optional")
    void shouldReturnExceptionWhenOptionalIsEmpty() {
        when(orderRepository.getOrderById(1)).thenReturn(Optional.empty());
        NotFoundException notFoundException = assertThrows(NotFoundException.class, () -> {
            orderService.calculateTotal(1);
        });
        assertEquals("Заказа не существует!", notFoundException.getMessage());
        verify(orderRepository,times(1)).getOrderById(1);
    }
    @Test
    @DisplayName("Должен возвращать корректное вычисление с нулевым количеством или ценой")
    void shouldReturnCorrectTotalPrice(){
        Order testOrder = new Order("Fish",0, 0.0);
        when(orderRepository.getOrderById(4)).thenReturn(Optional.of(testOrder));
        double result = orderService.calculateTotal(4);
        assertEquals(0.0, result);
        verify(orderRepository,times(1)).getOrderById(4);
    }
}