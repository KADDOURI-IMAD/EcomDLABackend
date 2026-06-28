package com.example.ecommerce.service;
import com.example.ecommerce.dto.*;
import com.example.ecommerce.entity.*;
import com.example.ecommerce.repository.OrderRepository;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
@Service
public class OrderService {
  private final OrderRepository repo;
  public OrderService(OrderRepository repo) { this.repo = repo; }
  public List<Order> findAll() { return repo.findAll(); }
  public Order checkout(CheckoutRequest req) {
    BigDecimal total = req.items().stream()
      .map(i -> i.price().multiply(BigDecimal.valueOf(i.quantity())))
      .reduce(BigDecimal.ZERO, BigDecimal::add);
    Order order = Order.builder().customerName(req.customerName()).email(req.email()).address(req.address()).total(total).status(OrderStatus.CONFIRMED).createdAt(LocalDateTime.now()).build();
    List<OrderItem> items = req.items().stream().map(i -> OrderItem.builder().productId(i.productId()).title(i.title()).price(i.price()).quantity(i.quantity()).thumbnail(i.thumbnail()).order(order).build()).toList();
    order.setItems(items);
    return repo.save(order);
  }
}
