package com.mystore.productservice.dto;

import lombok.Data;

@Data
public class ProductOrderView {
    private Long id;
    private String name;
    private Double price;
    private Integer quantity;

}
