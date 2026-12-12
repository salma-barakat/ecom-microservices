package com.ecommerce.order.clients;

import com.ecommerce.order.dto.ProductDTO;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

import java.util.UUID;

@HttpExchange("/api/products")
public interface ProductServiceClient {

    @GetExchange("/{id}")
    ProductDTO getProductById(@PathVariable UUID id);
}
