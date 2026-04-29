package com.code.order_management.service;

import com.code.order_management.entity.Order;
import com.code.order_management.repository.OrderRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @InjectMocks
    private OrderServiceImpl orderService;

    @Test
    void saveOrderTest() {

        Order order = Order.builder()
                .customerName("Harshil")
                .productName("Laptop")
                .quantity(2)
                .price(50000.0)
                .status("Pending")
                .build();

        when(orderRepository.save(order)).thenReturn(order);

        Order saved = orderService.saveOrder(order);

        assertEquals("Harshil", saved.getCustomerName());
    }
}