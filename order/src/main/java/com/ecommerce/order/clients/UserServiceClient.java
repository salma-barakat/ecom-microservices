package com.ecommerce.order.clients;

import com.ecommerce.order.dto.UserResponse;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

import java.util.UUID;

@HttpExchange("/api")
public interface UserServiceClient {

    @GetExchange("/user/{id}")
    public UserResponse getUserDetails(@PathVariable UUID id);
}
