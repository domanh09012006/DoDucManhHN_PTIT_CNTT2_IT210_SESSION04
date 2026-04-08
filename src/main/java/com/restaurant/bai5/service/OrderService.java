package com.restaurant.bai5.service;

import com.restaurant.bai5.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service("orderService5")
public class OrderService {
    private final OrderRepository orderRepository;
    @Autowired
    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }
    public String getOrder(Long id) { return orderRepository.findById(id); }
    public String createOrder(String info) { return orderRepository.save(info); }
    public String cancelOrder(Long id) { return orderRepository.delete(id); }
}