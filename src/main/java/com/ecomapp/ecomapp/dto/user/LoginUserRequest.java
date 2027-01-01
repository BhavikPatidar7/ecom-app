package com.ecomapp.ecomapp.dto.user;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

@Data
@NoArgsConstructor
public class LoginUserRequest {
    @NonNull
    private String userName;
    @NonNull
    private String password;
}
