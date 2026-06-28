package com.example.ecommerce.dto;
import java.math.BigDecimal;
public record CheckoutItem(Long productId, String title, BigDecimal price, Integer quantity, String thumbnail) {}
