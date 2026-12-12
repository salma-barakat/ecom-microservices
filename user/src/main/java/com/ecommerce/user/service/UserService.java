package com.ecommerce.user.service;

import com.ecommerce.user.exception.UserNotFoundException;
import com.ecommerce.user.model.Users;
import com.ecommerce.user.repo.UserRepo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@Slf4j
public class UserService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private JWTService jwtService;

    @Autowired
    private AuthenticationManager authManager;

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    public Users register(Users user) {
        user.setPassword(encoder.encode(user.getPassword()));
        return userRepo.save(user);
    }

    public String verify(Users user) {
        Authentication authentication = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(user.getEmail(), user.getPassword())
        );
        if (authentication.isAuthenticated()) {
            return jwtService.generateToken(user.getEmail());
        }
        else{
            return "fail";
        }
    }

    public Users getUserDetails(UUID userId) {
        log.info("inside getUserDetails for user with id: " + userId);
        Optional<Users> user = userRepo.findById(userId);
        if(user.isEmpty()){
            log.warn("User not found with id: {}" , userId);
            throw new UserNotFoundException("User not found with id: " + userId);
        }
        log.info("user is: {}", user.toString());
        return user.get();
    }
}
