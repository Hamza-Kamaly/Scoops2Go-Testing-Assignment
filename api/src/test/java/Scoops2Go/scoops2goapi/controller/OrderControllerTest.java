package Scoops2Go.scoops2goapi.controller;

import Scoops2Go.scoops2goapi.dto.OrderDTO;
import Scoops2Go.scoops2goapi.dto.ProductDTO;
import Scoops2Go.scoops2goapi.dto.TreatDTO;
import Scoops2Go.scoops2goapi.service.OrderService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Integration tests for OrderController REST API
 * Student: Hamza Kamaly (23679613)
 */
@WebMvcTest(OrderController.class)
@DisplayName("OrderController Integration Tests")
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private OrderService orderService;

    @Test
    @DisplayName("Create order returns 201 Created")
    void createOrder_WithValidBasket_Returns201() throws Exception {
        List<ProductDTO> products = List.of(
                new ProductDTO(1L, "Standard", new BigDecimal("1.00"), null, null, "CONE"),
                new ProductDTO(2L, "Chocolate", new BigDecimal("2.00"), null, null, "FLAVOR"));

        TreatDTO treat = new TreatDTO(products);
        // orderId=0, orderTime, total, delivery, minutes=0, promotion=null, basketItems
        OrderDTO orderDTO = new OrderDTO(0L, LocalDateTime.now(), BigDecimal.ZERO, BigDecimal.ZERO, 0, null,
                List.of(treat));
        OrderDTO savedOrder = new OrderDTO(1L, LocalDateTime.now(), new BigDecimal("5.50"), new BigDecimal("2.50"), 23,
                null, List.of(treat));

        when(orderService.createOrder(any(OrderDTO.class))).thenReturn(savedOrder);

        mockMvc.perform(post("/api/order")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(orderDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.orderId").value(1));
    }

    @Test
    @DisplayName("Get order by ID returns 200 OK")
    void getOrderById_WithValidId_Returns200() throws Exception {
        OrderDTO orderDTO = new OrderDTO(1L, LocalDateTime.now(), new BigDecimal("5.50"), new BigDecimal("2.50"), 23,
                null, List.of());
        when(orderService.getOrderById(1L)).thenReturn(orderDTO);

        mockMvc.perform(get("/api/order/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.orderId").value(1));
    }
}
