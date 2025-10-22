package com.ebay.order.service;

import com.ebay.order.entity.Order;
import com.ebay.order.repository.OrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @InjectMocks
    private OrderService orderService;

    private Order order1;
    private Order order2;

    @BeforeEach
    public void setUp() {
        // Set up sample data for testing
        order1 = new Order(1L, "Laptop", 1, 1200.50, 1200.50, "John Doe", "john.doe@example.com", null, Order.OrderStatus.PENDING, "123 Elm Street, NY, USA", "Credit Card", Order.PaymentStatus.PENDING);
        order2 = new Order(2L, "Smartphone", 2, 699.99, 1399.98, "Jane Smith", "jane.smith@example.com", null, Order.OrderStatus.SHIPPED, "456 Oak Avenue, CA, USA", "PayPal", Order.PaymentStatus.COMPLETED);
    }

    @Test
    public void testGetAllOrders() {
        when(orderRepository.findAll()).thenReturn(Arrays.asList(order1, order2));

        var result = orderService.getAllOrders();

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("Laptop", result.get(0).getProductName());
        assertEquals("Smartphone", result.get(1).getProductName());

        verify(orderRepository, times(1)).findAll();
    }

    @Test
    public void testGetOrderByIdFound() {
        when(orderRepository.findById(1L)).thenReturn(Optional.of(order1));

        var result = orderService.getOrderById(1L);

        assertNotNull(result);
        assertEquals("Laptop", result.getProductName());
        assertEquals(1L, result.getId());

        verify(orderRepository, times(1)).findById(1L);
    }

    @Test
    public void testGetOrderByIdNotFound() {
        when(orderRepository.findById(999L)).thenReturn(Optional.empty());

        var result = orderService.getOrderById(999L);

        assertNull(result);

        verify(orderRepository, times(1)).findById(999L);
    }
}

