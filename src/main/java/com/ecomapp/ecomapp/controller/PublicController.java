package com.ecomapp.ecomapp.controller;

import com.ecomapp.ecomapp.entity.User;
import com.ecomapp.ecomapp.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public")
public class PublicController {
    @Autowired
    private UserService userService;
    @GetMapping("/health-check")
    public ResponseEntity<String> healthCheck(){
        return new ResponseEntity<>("ok", HttpStatus.OK);
    }

    @PostMapping("/sign-in")
    public ResponseEntity<User> createUser(@RequestBody User user){
        return userService.createUser(user);
    }

}
