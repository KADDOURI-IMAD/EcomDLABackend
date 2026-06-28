package com.example.ecommerce.dto;
import java.math.BigDecimal;
import java.util.List;
public record ProductDto(Long id, String title, String description, String category, BigDecimal price, Double discountPercentage, Double rating, Integer stock, String thumbnail, List<String> images) {}
