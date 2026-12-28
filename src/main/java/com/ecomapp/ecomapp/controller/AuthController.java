package com.ecomapp.ecomapp.controller;

import com.ecomapp.ecomapp.entity.User;

import com.ecomapp.ecomapp.services.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/sign-in")
    public ResponseEntity<User> createUser(@RequestBody User user){
        return authService.createUser(user);
    }

    @PostMapping("/login")
    public ResponseEntity<String> userLogin(@RequestBody User user){
        return authService.login(user);
    }
}
