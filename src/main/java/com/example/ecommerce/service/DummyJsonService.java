package com.example.ecommerce.service;
import com.example.ecommerce.dto.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
@Service
public class DummyJsonService {
  private final RestClient restClient;
  @Value("${dummyjson.base-url}") private String baseUrl;
  public DummyJsonService(RestClient restClient) { this.restClient = restClient; }
  public ProductResponse getProducts(int limit, int skip) {
    return restClient.get().uri(baseUrl + "/products?limit={limit}&skip={skip}", limit, skip).retrieve().body(ProductResponse.class);
  }
  public ProductResponse searchProducts(String q) {
    return restClient.get().uri(baseUrl + "/products/search?q={q}", q).retrieve().body(ProductResponse.class);
  }
  public ProductDto getProduct(Long id) {
    return restClient.get().uri(baseUrl + "/products/{id}", id).retrieve().body(ProductDto.class);
  }
}
