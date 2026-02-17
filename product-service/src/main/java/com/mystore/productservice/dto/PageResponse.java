package com.mystore.productservice.dto;

import lombok.Data;
import java.util.List;

@Data
public class PageResponse {
    private List<ProductResponse> content;        // Current page data
    private int page;               // Current page number
    private int size;               // Page size
    private long totalElements;     // Total items in DB
    private int totalPages;         // Total number of pages
    private boolean last;           // Is this the last page
}

