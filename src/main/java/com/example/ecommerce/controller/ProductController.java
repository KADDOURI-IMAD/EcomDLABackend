package com.example.ecommerce.controller;
import com.example.ecommerce.dto.*;
import com.example.ecommerce.service.DummyJsonService;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/products")
public class ProductController {
  private final DummyJsonService service;
  public ProductController(DummyJsonService service) { this.service = service; }
  @GetMapping public ProductResponse all(@RequestParam(defaultValue="30") int limit, @RequestParam(defaultValue="0") int skip) { return service.getProducts(limit, skip); }
  @GetMapping("/search") public ProductResponse search(@RequestParam String q) { return service.searchProducts(q); }
  @GetMapping("/{id}") public ProductDto one(@PathVariable Long id) { return service.getProduct(id); }
}
