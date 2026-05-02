package com.microservice.inventory.service;

import java.time.Duration;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import com.microservice.inventory.repo.ProductRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {

    private final RedisTemplate<String, Object> redisTemplate;
    private final ProductRepository productRepository;

    public Boolean checkStock(String productId) {

        String key = "product:" + productId;

        // 1. Check Redis Cache
        Object stockStatus = redisTemplate.opsForValue().get(key);

        if (stockStatus != null) {
            log.info("Stock fetched from Redis for productId: {}", productId);
            return (Boolean) stockStatus;
        }

        // 2. if data not found from Redis cache then → Fetch from DB
        log.info("Data not found from Redis, then Fetching from DB for productId: {}", productId);

        Boolean isAvailable = productRepository.findById(productId).map(product -> product.getIsAvailable()).orElse(false);

        // 3. Store in Redis (ONLY ONCE)
        redisTemplate.opsForValue().set(key, isAvailable, Duration.ofMinutes(10));

        log.info("Stored in Redis for productId: {}", productId);

        // 4. Return response
        return isAvailable;
    }
}