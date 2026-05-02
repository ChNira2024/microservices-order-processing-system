package com.microservice.order.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.microservice.order.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {}
