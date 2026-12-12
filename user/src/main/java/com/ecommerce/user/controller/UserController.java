package com.ecommerce.user.controller;

import com.ecommerce.user.model.Users;
import com.ecommerce.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RequiredArgsConstructor
@RestController
public class UserController {
    private final UserService userService;

    @PostMapping("/register")
    public Users register(@RequestBody Users user) {
        return userService.register(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody Users user) {
        return userService.verify(user);
    }

    @GetMapping("/api/user/{userId}")
    public ResponseEntity<Users> getUserDetails(@PathVariable UUID userId){
        return ResponseEntity.ok(userService.getUserDetails(userId));
    }

}
