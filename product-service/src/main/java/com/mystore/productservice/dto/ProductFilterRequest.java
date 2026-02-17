package com.mystore.productservice.dto;

import java.util.List;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Data;

@Data
public class ProductFilterRequest {
    private List<String> categories;      
    private List<String> brands; 
    
    @Min(0)
    private Double priceMin; 
    
    @Max(0)
    private Double priceMax;              
    private Boolean availability;         
    private String search;                
}
