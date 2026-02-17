package com.mystore.productservice.util;

import java.util.Set;

import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import com.mystore.productservice.exception.BadRequestException;

@Component
public class PaginationValidator {
    private final Set<String> allowedSortFields = Set.of("id", "name", "price", "createdAt");
    private final int maxPageSize = 50;

    public void validatePageable(Pageable pageable){
        
        if(pageable.getPageSize() <= 0 || pageable.getPageSize() > maxPageSize){
            throw new BadRequestException("Page size must be between 1 and " + maxPageSize);
        }
        pageable.getSort().forEach((order)->{
            if(!allowedSortFields.contains(order.getProperty())) 
                throw new BadRequestException("Sorting by " + order + " is not allowed. Allowed fields: " + allowedSortFields);
        });
    }

}
