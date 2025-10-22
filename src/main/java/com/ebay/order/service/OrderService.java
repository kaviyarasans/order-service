package com.ebay.order.service;

import com.ebay.order.entity.Order;
import com.ebay.order.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository ordersRepository;

    public List<Order> getAllOrders() {
        return ordersRepository.findAll();
    }

    public Order getOrderById(Long id) {
        return ordersRepository.findById(id).orElse(null);
    }
}
