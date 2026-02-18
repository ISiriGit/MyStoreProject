package com.mystore.orderservice.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "orders")
@Data
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;  

    private Long userId;

    private LocalDateTime orderDate; 

    private Double totalAmount;  

    @Enumerated(EnumType.STRING)
    private OrderStatus status; 

    @OneToMany(
        mappedBy = "order",
        cascade = CascadeType.ALL,
        orphanRemoval = true,
        fetch = FetchType.LAZY
    )
    private List<OrderItem> items;  // Items in this order

    @PrePersist
    protected void onCreate() {
        orderDate = LocalDateTime.now();
    }
}
