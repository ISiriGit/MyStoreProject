package com.mystore.productservice.service;

import com.mystore.productservice.dto.ProductCreateRequest;
import com.mystore.productservice.dto.ProductUpdateRequest;
import com.mystore.productservice.exception.ProductNotFoundException;
import com.mystore.productservice.mapper.ProductMapper;
import com.mystore.productservice.model.Product;
import com.mystore.productservice.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {

    private ProductRepository productRepository;

    public ProductService (ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    public Product createProduct(ProductCreateRequest product){        
        return productRepository.save(ProductMapper.toEntity(product)); //returns saved product with generated ID and timestamps
    }
    
    public Product getProductById(Long id){
        return productRepository.findById(id)
                                .orElseThrow(()->new ProductNotFoundException("Product not found with id: " + id));
    }

    public Product updateProduct(Long id, ProductUpdateRequest product){
        
        Product existingProduct = getProductById(id);
        if(product.getName() != null ) existingProduct.setName(product.getName());
        if(product.getDescription() != null) existingProduct.setDescription(product.getDescription());
        if(product.getPrice() != null) existingProduct.setPrice(product.getPrice());
        if(product.getQuantity() != null) existingProduct.setQuantity(product.getQuantity());
        return productRepository.save(existingProduct); //returns updated product
    }

    public void deleteProduct(Long id){
        Product product = getProductById(id);
        productRepository.delete(product);
    }

    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }
}
