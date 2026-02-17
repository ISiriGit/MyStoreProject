package com.mystore.productservice.repository;

import com.mystore.productservice.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends 
            JpaRepository<Product, Long> , JpaSpecificationExecutor<Product>{
    // Basic CRUD is already provided by JpaRepository
}
