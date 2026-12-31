package com.ecomapp.ecomapp.controller;

import com.ecomapp.ecomapp.dto.LoginUserRequest;
import com.ecomapp.ecomapp.dto.UserRequest;
import com.ecomapp.ecomapp.dto.UserResponse;

import com.ecomapp.ecomapp.services.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(name = "Authentication endpoints")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/signin")
    @Operation(summary = "Create account")
    public ResponseEntity<UserResponse> createUser(@RequestBody UserRequest userRequest){
        return authService.createUser(userRequest);
    }

    @PostMapping("/login")
    @Operation(summary = "Login")
    public ResponseEntity<String> userLogin(@RequestBody LoginUserRequest loginUserRequest){
        return authService.login(loginUserRequest);
    }
}
