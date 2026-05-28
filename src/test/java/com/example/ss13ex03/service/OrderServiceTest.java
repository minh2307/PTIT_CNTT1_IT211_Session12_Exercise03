package com.example.ss13ex03.service;

import com.example.ss13ex03.model.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class OrderServiceTest {

    @InjectMocks
    private OrderService orderService;

    @Test
    void getAllOrders_ReturnNonEmptyList() {
        List<Order> orders = orderService.getAllOrders();
        assertNotNull(orders);
        assertFalse(orders.isEmpty());
        assertEquals(2, orders.size());
    }

    @Test
    void getOrderById_Found() {
        Order order = orderService.getOrderById(1L);
        assertNotNull(order);
        assertEquals(1L, order.getId());
        assertEquals("John Doe", order.getCustomerName());
    }

    @Test
    void getOrderById_NotFound_ThrowException() {
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            orderService.getOrderById(99L);
        });
        assertTrue(exception.getMessage().contains("Order not found with id: 99"));
    }

    @Test
    void addOrder_Success() {
        Order newOrder = new Order(null, "Alice", "Tablet", 1, 400.0);
        Order added = orderService.addOrder(newOrder);

        assertNotNull(added);
        assertNotNull(added.getId());
        assertEquals("Alice", added.getCustomerName());
        assertEquals(3, orderService.getAllOrders().size());
    }

    @Test
    void updateOrder_Success() {
        Order updateDetails = new Order(null, "John Updated", "Laptop Pro", 2, 2500.0);
        Order updated = orderService.updateOrder(1L, updateDetails);

        assertNotNull(updated);
        assertEquals(1L, updated.getId());
        assertEquals("John Updated", updated.getCustomerName());
        assertEquals("Laptop Pro", updated.getProduct());
        assertEquals(2, updated.getQuantity());
        assertEquals(2500.0, updated.getTotalAmount());
    }

    @Test
    void deleteOrder_RemovesElement() {
        int initialSize = orderService.getAllOrders().size();
        orderService.deleteOrder(1L);

        assertEquals(initialSize - 1, orderService.getAllOrders().size());
        assertThrows(RuntimeException.class, () -> {
            orderService.getOrderById(1L);
        });
    }
}
