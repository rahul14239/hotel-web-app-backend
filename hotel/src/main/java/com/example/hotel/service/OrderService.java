package com.example.hotel.service;

import com.example.hotel.model.Order;
import com.example.hotel.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository repo;

    public Order saveOrder(Order order) {
        order.setCreatedAt(LocalDateTime.now());
        return repo.save(order);
    }

    public List<Order> getAllOrders() {
        return repo.findAll();
    }


}
