package com.microservice.notification.dto;

import lombok.Data;

@Data
public class Order {


    private Long id;

    private String productId;
    private String status;
}