package com.ecommerce.order.dto;

import lombok.Data;
import java.time.LocalDate;
import java.util.UUID;

@Data
public class UserResponse {
        private UUID id;
        private String firstName;
        private String lastName;
        private String email;
        private LocalDate dateOfBirth;
        private String phoneNumber;
        private String country;
        private String city;
        private String address;
        private String gender;

}
