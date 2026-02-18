package com.mystore.orderservice.dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.Data;

@Data
public class OrderResponse {

    private Long orderId;

    private Long userId;

    private LocalDateTime orderDate;

    private Double totalAmount;

    private String status;

   private List<OrderItemResponse> items;
}
