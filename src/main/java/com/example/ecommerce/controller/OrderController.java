package com.example.ecommerce.controller;
import com.example.ecommerce.dto.CheckoutRequest;
import com.example.ecommerce.entity.Order;
import com.example.ecommerce.service.OrderService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/orders")
public class OrderController {
  private final OrderService service;
  public OrderController(OrderService service) { this.service = service; }
  @GetMapping public List<Order> all() { return service.findAll(); }
  @PostMapping("/checkout") public Order checkout(@RequestBody CheckoutRequest req) { return service.checkout(req); }
}
