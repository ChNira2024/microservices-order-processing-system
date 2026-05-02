package com.microservice.order.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.microservice.order.dto.OrderEvent;
import com.microservice.order.entity.Order;
import com.microservice.order.inventory.InventoryClient;
import com.microservice.order.repo.OrderRepository;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class OrderService {

    @Autowired
    private InventoryClient inventoryClient;
    
    @Autowired
    private OrderRepository orderRepository;
    
    private final KafkaTemplate<String, Object> kafkaTemplate = null;

    @CircuitBreaker(name = "inventoryService", fallbackMethod = "fallback")
    public String placeOrder(String productId) {

        log.info("Checking inventory for product: {}", productId);

        Boolean inStock = inventoryClient.checkStock(productId);
        
        if(inStock) {
        	 Order order = new Order();
             order.setProductId(productId);
             order.setStatus("CREATED");
             orderRepository.save(order);
             
             log.info("Order saved in DB");
             
             OrderEvent event = new OrderEvent(order.getId(), productId, "CREATED");
             kafkaTemplate.send("order-topic", event);

             log.info("Order event published to Kafka");
             return "Order Placed "+order;
        }
        else {
        	log.info("Order out of Stock");
        	return "Order out of Stock";
        }
        //return inStock ? "Order Placed" : "Out of Stock";
    }
    public String fallback(String productId, Throwable t) {
        log.error("Fallback triggered due to: {}", t.getMessage());
        return "Service temporarily unavailable";
    }
}