package com.ebay.order.controller;

import com.ebay.order.entity.Order;
import com.ebay.order.service.OrderService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@ExtendWith(MockitoExtension.class)
public class OrderControllerTest {

    private MockMvc mockMvc;

    @InjectMocks
    private OrderController orderController;

    @Mock
    private OrderService orderService;

    @BeforeEach
    public void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(orderController).build();
    }

    @Test
    public void testGetAllOrders() throws Exception {
        when(orderService.getAllOrders()).thenReturn(List.of(
                new Order(1L, "Laptop", 1, 1500.0, 1500.0, "John Doe", "john@example.com", LocalDate.now(), Order.OrderStatus.PENDING,
                        "1234 Elm St", "Credit Card", Order.PaymentStatus.PENDING),
                new Order(2L, "Smartphone", 2, 800.0, 1600.0, "Jane Smith", "jane@example.com", LocalDate.now(), Order.OrderStatus.SHIPPED,
                        "5678 Oak St", "Debit Card", Order.PaymentStatus.COMPLETED)
        ));

        mockMvc.perform(get("/orders"))
                .andExpect(status().isOk());
    }

    @Test
    public void testGetOrderById() throws Exception {
        Order order = new Order(1L, "Laptop", 1, 1500.0, 1500.0, "John Doe", "john@example.com", LocalDate.now(),
                Order.OrderStatus.PENDING, "1234 Elm St", "Credit Card", Order.PaymentStatus.PENDING);

        when(orderService.getOrderById(1L)).thenReturn(order);

        mockMvc.perform(get("/orders/1"))
                .andExpect(status().isOk());
    }

    @Test
    public void testGetOrderByIdNotFound() throws Exception {
        when(orderService.getOrderById(99L)).thenReturn(null);

        mockMvc.perform(get("/orders/99"))
                .andExpect(status().isNotFound());
    }
}
