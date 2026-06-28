package com.example.ecommerce.dto;
import java.util.List;
public record CheckoutRequest(String customerName, String email, String address, List<CheckoutItem> items) {}
