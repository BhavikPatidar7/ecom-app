package com.ecomapp.ecomapp.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class UserResponse {
    private String userName;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private boolean isActive;
    private AddressDto address;
}
