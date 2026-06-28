package com.example.ecommerce;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestClient;
@SpringBootApplication
public class EcommerceApplication {
  public static void main(String[] args) { SpringApplication.run(EcommerceApplication.class, args); }
  @Bean RestClient restClient(RestClient.Builder builder) { return builder.build(); }
}
