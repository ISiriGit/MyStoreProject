package com.mystore.productservice.controller;

import com.mystore.productservice.dto.ProductCreateRequest;
import com.mystore.productservice.dto.ProductResponse;
import com.mystore.productservice.dto.ProductUpdateRequest;
import com.mystore.productservice.mapper.ProductMapper;
import com.mystore.productservice.model.Product;
import com.mystore.productservice.service.ProductService;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("api/products")
public class ProductController {

    public ProductService productService;

    public ProductController(ProductService productService){
        this.productService = productService;
    }
    
    @PostMapping
    public ResponseEntity<ProductResponse> createProduct(@Valid @RequestBody ProductCreateRequest request){
        Product product_saved = productService.createProduct(request);

       return new ResponseEntity<>(ProductMapper.toResponse(product_saved), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getProductById(@PathVariable Long id){
        Product product_saved = productService.getProductById(id);
        return new ResponseEntity<>(ProductMapper.toResponse(product_saved), HttpStatus.OK);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ProductResponse> updateProduct(@Valid @RequestBody ProductUpdateRequest request, @PathVariable Long id){
        Product product_saved = productService.updateProduct(id,request);
        return new ResponseEntity<>(ProductMapper.toResponse(product_saved),HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id){
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<ProductResponse>> getAllProducts(){
        List<Product> products = productService.getAllProducts();
        List<ProductResponse> response = products.stream().map(ProductMapper::toResponse).toList();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }
}
