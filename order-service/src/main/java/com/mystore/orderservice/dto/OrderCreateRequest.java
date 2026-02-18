package com.mystore.orderservice.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.List;
import lombok.Data;

@Data
public class OrderCreateRequest {

    @NotNull(message = "userId is required")
    private Long userId;

    @NotNull(message = "Order items are required")
    @Size(min = 1, message = "At least one item must be in the order")
    private List<OrderItemRequest> items;

}
