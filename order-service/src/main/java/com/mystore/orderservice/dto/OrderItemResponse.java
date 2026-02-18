package com.mystore.orderservice.dto;

import lombok.Data;

@Data
public class OrderItemResponse {
    private Long productId;   
    private String productName;  
    private Double priceAtPurchase;  
    private Integer quantity;
}
