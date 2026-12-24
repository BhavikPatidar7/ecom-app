package com.ecomapp.ecomapp.controller;

import com.ecomapp.ecomapp.entity.User;
import com.ecomapp.ecomapp.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("user")
public class UserController {

    @Autowired
    private UserService userService;
    @GetMapping("get-all")
    public ResponseEntity<List<User>> getAllUser(){
        return userService.getAllUser();
    }

    @PostMapping("create-user")
    public ResponseEntity<?> createUser(@RequestBody User user){
        return userService.createUser(user);
    }

    @PostMapping("delete-user/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id){
        return userService.deleteUser(id);
    }

    @PutMapping("update-user/{id}")
    public ResponseEntity<User> updateUser(@RequestBody User user, @PathVariable Long id){
        return userService.updateUser(user, id);
    }
}
