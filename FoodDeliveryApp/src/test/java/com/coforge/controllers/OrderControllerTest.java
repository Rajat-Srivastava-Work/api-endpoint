package com.coforge.controllers;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.coforge.entities.Order;
import com.coforge.entities.OrderStatus;
import com.coforge.services.OrderServiceInterface;

@ExtendWith(MockitoExtension.class)
class OrderControllerTest {

    @Mock
    private OrderServiceInterface orderService;

    @InjectMocks
    private OrderController orderController;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(orderController).build();
    }

    @Test
    void shouldReturnOrdersByCustomerId() throws Exception {
        Order order = new Order();
        order.setOrderId(101L);
        order.setCustomerId(1L);
        order.setTotalAmount(250.0);
        order.setStatus(OrderStatus.PLACED);

        when(orderService.getOrdersByCustomerId(1L)).thenReturn(List.of(order));

        mockMvc.perform(get("/api/orders/customer/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].orderId").value(101))
                .andExpect(jsonPath("$[0].customerId").value(1));
    }

    @Test
    void shouldReturnOrdersByRestaurantId() throws Exception {
        Order order = new Order();
        order.setOrderId(202L);
        order.setCustomerId(2L);
        order.setTotalAmount(400.0);
        order.setStatus(OrderStatus.PLACED);

        when(orderService.getOrdersByRestaurantId(5L)).thenReturn(List.of(order));

        mockMvc.perform(get("/api/orders/restaurant/5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].orderId").value(202))
                .andExpect(jsonPath("$[0].customerId").value(2));
    }
}
