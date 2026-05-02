package com.microservice.inventory.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/inventory")
@Slf4j
public class InventoryController {

	@GetMapping("/check/{productId}")
    public Boolean checkStock(@PathVariable String productId) throws InterruptedException {
        log.info("Checking stock for {}", productId);
        if (productId.equals("101")) {
            Thread.sleep(1000);
            return true;//mock
        } else {
            throw new RuntimeException("fail");
        }
    }
}