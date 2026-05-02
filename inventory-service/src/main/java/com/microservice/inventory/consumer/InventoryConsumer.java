package com.microservice.inventory.consumer;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;

import com.microservice.inventory.entity.Order;
import com.microservice.inventory.service.ProductService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class InventoryConsumer {
	
	@Autowired
	private ProductService productService;

	@KafkaListener(topics = "order-topic")
	public void consume(Order order) {

		log.info("Received order event");

		Boolean available = productService.checkStock(order.getProductId());

		if (!available) {
			log.error("Out of stock");
		}
	}
}
