package com.ecomapp.ecomapp.controller;

import com.ecomapp.ecomapp.entity.User;
import com.ecomapp.ecomapp.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("user")
public class UserController {

    @Autowired
    private UserService userService;
    @GetMapping("get-all")
    @PreAuthorize("hasAuthority('USER_DELETE')")
    public ResponseEntity<List<User>> getAllUser(){
        return userService.getAllUser();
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
