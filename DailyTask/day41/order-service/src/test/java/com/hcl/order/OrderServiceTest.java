package com.hcl.order;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.ArgumentCaptor;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.BDDMockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private NotificationSender notificationSender;

    @InjectMocks
    private OrderService orderService;

    @Test
    @DisplayName("Create order successfully")
    void testCreateOrder() {

        Order savedOrder = new Order(1L, "Varshini", 1500.0);

        when(orderRepository.save(any(Order.class)))
                .thenReturn(savedOrder);

        Order result = orderService.createOrder(
                "Varshini", 1500.0);

        assertEquals(1L, result.getId());
        assertEquals("Varshini", result.getCustomerName());
        assertEquals(1500.0, result.getAmount(), 0.001);

        verify(orderRepository, times(1))
                .save(any(Order.class));

        verify(notificationSender, times(1))
                .sendConfirmation(savedOrder);
    }

    @Test
    @DisplayName("Reject invalid customer name")
    void testInvalidCustomerName() {

        assertThrows(
                IllegalArgumentException.class,
                () -> orderService.createOrder("", 1500.0)
        );

        verify(orderRepository, never())
                .save(any(Order.class));

        verifyNoInteractions(notificationSender);
    }

    @Test
    @DisplayName("Reject invalid order amount")
    void testInvalidAmount() {

        assertThrows(
                IllegalArgumentException.class,
                () -> orderService.createOrder("Varshini", -500)
        );

        verifyNoInteractions(
                orderRepository, notificationSender);
    }

    @Test
    @DisplayName("Handle repository failure")
    void testRepositoryFailure() {

        when(orderRepository.save(any(Order.class)))
                .thenThrow(new RuntimeException("Database failure"));

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> orderService.createOrder(
                        "Varshini", 1500.0)
        );

        assertEquals("Database failure",
                exception.getMessage());

        verify(orderRepository, times(1))
                .save(any(Order.class));

        verify(notificationSender, never())
                .sendConfirmation(any(Order.class));
    }

    @Test
    @DisplayName("Retrieve existing order using BDDMockito")
    void testGetOrder() {

        Order order = new Order(1L, "Varshini", 1500.0);

        given(orderRepository.findById(1L))
                .willReturn(Optional.of(order));

        Order result = orderService.getOrder(1L);

        assertEquals(1L, result.getId());
        assertEquals("Varshini", result.getCustomerName());

        then(orderRepository).should(times(1))
                .findById(1L);

        verifyNoInteractions(notificationSender);
    }

    @Test
    @DisplayName("Reject non-existing order")
    void testOrderNotFound() {

        when(orderRepository.findById(99L))
                .thenReturn(Optional.empty());

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> orderService.getOrder(99L)
        );

        assertEquals("Order not found",
                exception.getMessage());

        verify(orderRepository).findById(99L);
        verifyNoInteractions(notificationSender);
    }

    @Test
    @DisplayName("Capture saved order using ArgumentCaptor")
    void testArgumentCaptor() {

        Order savedOrder = new Order(1L, "Varshini", 2000.0);

        when(orderRepository.save(any(Order.class)))
                .thenReturn(savedOrder);

        orderService.createOrder("Varshini", 2000.0);

        ArgumentCaptor<Order> captor =
                ArgumentCaptor.forClass(Order.class);

        verify(orderRepository).save(captor.capture());

        Order capturedOrder = captor.getValue();

        assertAll(
            () -> assertNull(capturedOrder.getId()),
            () -> assertEquals(
                    "Varshini", capturedOrder.getCustomerName()),
            () -> assertEquals(
                    2000.0, capturedOrder.getAmount(), 0.001)
        );

        verify(notificationSender)
                .sendConfirmation(savedOrder);
    }
}