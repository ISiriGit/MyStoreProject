package com.mystore.productservice.controller;

import com.mystore.productservice.dto.PageResponse;
import com.mystore.productservice.dto.ProductCreateRequest;
import com.mystore.productservice.dto.ProductFilterRequest;
import com.mystore.productservice.dto.ProductOrderView;
import com.mystore.productservice.dto.ProductResponse;
import com.mystore.productservice.dto.ProductUpdateRequest;
import com.mystore.productservice.mapper.ProductMapper;
import com.mystore.productservice.model.Product;
import com.mystore.productservice.service.ProductService;
import com.mystore.productservice.util.PaginationValidator;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import jakarta.validation.Valid;

@RestController
@RequestMapping("api/products")
public class ProductController {

    public ProductService productService;
    public PaginationValidator paginationValidator;

    public ProductController(ProductService productService, PaginationValidator paginationValidator){
        this.productService = productService;
        this.paginationValidator = paginationValidator;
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

    // @GetMapping
    // public ResponseEntity<List<ProductResponse>> getAllProducts(){
    //     List<Product> products = productService.getAllProducts();
    //     List<ProductResponse> response = products.stream().map(ProductMapper::toResponse).toList();
    //     return new ResponseEntity<>(response,HttpStatus.OK);
    // }
   
    @GetMapping
    public ResponseEntity<PageResponse> getAllProducts(
        @Valid ProductFilterRequest filter,
        @PageableDefault(size = 5, sort = "id" , direction = Direction.ASC)Pageable pageable){

        paginationValidator.validatePageable(pageable);
        
        Page<Product> pages = productService.getAllProducts(filter, pageable);
        PageResponse response = new PageResponse();
        response.setContent(pages.getContent().stream()
                            .map(ProductMapper::toResponse).toList());
        response.setPage(pages.getNumber());
        response.setSize(pages.getSize());
        response.setTotalElements(pages.getTotalElements());
        response.setTotalPages(pages.getTotalPages());
        response.setLast(pages.isLast());   
        return new ResponseEntity<PageResponse>(response,HttpStatus.OK);
    }
    @PostMapping("/bulk")
    public ResponseEntity<List<ProductOrderView>> getProductsByIds(
            @RequestBody List<Long> ids) {
    
        List<Product> products = productService.getProductsByIds(ids);
    
        List<ProductOrderView> response = products.stream().map(
            (product)->{
                ProductOrderView dto = new ProductOrderView();
                dto.setId(product.getId());
                dto.setName(product.getName());
                dto.setPrice(product.getPrice());
                dto.setQuantity(product.getQuantity());
                return dto;
            }).toList();
        return ResponseEntity.ok(response);
    }    
}
