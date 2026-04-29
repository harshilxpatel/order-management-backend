package com.code.order_management.service;

import com.code.order_management.entity.Order;
import com.code.order_management.exception.ResourceNotFoundException;
import com.code.order_management.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    @Override
    public Order saveOrder(Order order) {
        return orderRepository.save(order);
    }

    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Override
    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order Not Found: " + id));
    }

    @Override
    public Order updateOrder(Long id, Order order) {

        Order existing = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order Not Found: " + id));

        existing.setCustomerName(order.getCustomerName());
        existing.setProductName(order.getProductName());
        existing.setQuantity(order.getQuantity());
        existing.setPrice(order.getPrice());
        existing.setStatus(order.getStatus());

        return orderRepository.save(existing);
    }

    @Override
    public void deleteOrder(Long id) {

        Order existing = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order Not Found: " + id));

        orderRepository.delete(existing);
    }
}