package com.microservice.notification.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.microservice.notification.dto.Order;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class NotificationService {

	@KafkaListener(topics = "order-created", groupId = "payment-group")
	public void process(Order order) {
	    log.info("Processing payment for {}", order.getId());
	}
}
