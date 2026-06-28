package com.example.ecommerce.dto;
import java.util.List;
public record ProductResponse(List<ProductDto> products, Integer total, Integer skip, Integer limit) {}
