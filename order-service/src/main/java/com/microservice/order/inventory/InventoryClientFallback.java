//package com.microservice.order.inventory;
//
//import org.springframework.stereotype.Component;
//
//@Component
//public class InventoryClientFallback implements InventoryClient {
//
//    @Override
//    public Boolean checkStock(String productId) {
//        System.out.println("🔥 FALLBACK TRIGGERED");
//        return false;
//    }
//}