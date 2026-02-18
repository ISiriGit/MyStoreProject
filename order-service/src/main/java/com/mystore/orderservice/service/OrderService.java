package com.mystore.orderservice.service;

import com.mystore.orderservice.client.ProductServiceClient;
import com.mystore.orderservice.dto.OrderCreateRequest;
import com.mystore.orderservice.dto.OrderItemResponse;
import com.mystore.orderservice.dto.OrderResponse;
import com.mystore.orderservice.dto.ProductDetails;
import com.mystore.orderservice.model.Order;
import com.mystore.orderservice.model.OrderItem;
import com.mystore.orderservice.model.OrderStatus;
import com.mystore.orderservice.repository.OrderRepository;

import jakarta.transaction.Transactional;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;


@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductServiceClient productServiceClient;

    public OrderService(OrderRepository orderRepository,
                    ProductServiceClient productServiceClient) {
         this.productServiceClient = productServiceClient;
        this.orderRepository = orderRepository;
    }

    @Transactional
    public OrderResponse createOrder(OrderCreateRequest request) {
        OrderResponse response= new OrderResponse();
        List<Long> productIds = request.getItems().stream()
                            .map((item)->item.getProductId()).toList();
        List<ProductDetails> products = productServiceClient.getProductsByIds(productIds);

        Order order = new Order();
        order.setUserId(request.getUserId());

        //build OrderItem
        List<OrderItem> orderItems = request.getItems().stream().map(item -> {
            ProductDetails product = products.stream()
                                    .filter(prod -> item.getProductId().equals(prod.getId()))
                                    .findFirst()
                                    .orElseThrow(() -> new RuntimeException("Product with ID "+item.getProductId()+" not found"));
        if(item.getQuantity() > product.getAvailableQuantity()){
            throw new RuntimeException("Stock is not sufficient for product Id: " + item.getProductId());
        }
        OrderItem orderItem = new OrderItem();
        orderItem.setProductId(product.getId());
        orderItem.setProductName(product.getName());
        orderItem.setPriceAtPurchase(product.getPrice());
        orderItem.setQuantity(item.getQuantity());
        return orderItem;

        }).toList();

        order.setItems(orderItems);

        Double totalAmount= orderItems.stream()
                        .mapToDouble(item -> item.getPriceAtPurchase() * item.getQuantity()).sum();
        order.setTotalAmount(totalAmount);
        order.setStatus(OrderStatus.PENDING);
        Order savedOrder=orderRepository.save(order);
        
        response.setOrderId(savedOrder.getId());
        response.setUserId(savedOrder.getUserId());
        response.setOrderDate(savedOrder.getOrderDate());
        response.setTotalAmount(savedOrder.getTotalAmount());
        response.setStatus(savedOrder.getStatus().name());
        response.setItems(savedOrder.getItems().stream()
            .map((item) -> {
                OrderItemResponse itemResponse = new OrderItemResponse();
                itemResponse.setProductId(item.getProductId());
                itemResponse.setProductName(item.getProductName());
                itemResponse.setPriceAtPurchase(item.getPriceAtPurchase());
                itemResponse.setQuantity(item.getQuantity());
                return itemResponse;
            }).toList());
        
        return response;
    }

    public OrderResponse getOrderById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
        return mapToResponse(order);
    }

    public OrderResponse updateOrderStatus(Long id, OrderStatus status){
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
        order.setStatus(status);
        return mapToResponse(orderRepository.save(order));
    }

    public void deleteOrder(Long id){
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
        orderRepository.delete(order);
    }

    private OrderResponse mapToResponse(Order order) {
        OrderResponse response = new OrderResponse();
        response.setOrderId(order.getId());
        response.setUserId(order.getUserId());
        response.setOrderDate(order.getOrderDate());
        response.setTotalAmount(order.getTotalAmount());
        response.setStatus(order.getStatus().name());
        List<OrderItemResponse> items = order.getItems().stream().map(item -> {
            OrderItemResponse i = new OrderItemResponse();
            i.setProductId(item.getProductId());
            i.setProductName(item.getProductName());
            i.setPriceAtPurchase(item.getPriceAtPurchase());
            i.setQuantity(item.getQuantity());
            return i;
        }).toList();
        response.setItems(items);
        return response;
    }
}
