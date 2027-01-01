package com.ecomapp.ecomapp.dto.user;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;


@Data
@NoArgsConstructor
public class UserRequest {
    @NonNull
    private String userName;
    private String firstName;
    private String lastName;
    @NonNull
    private String password;
    private String email;
    private String phone;
    private String profileUrl;
}
