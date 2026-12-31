package com.ecomapp.ecomapp.controller;

import com.ecomapp.ecomapp.dto.UserRequest;
import com.ecomapp.ecomapp.dto.UserResponse;
import com.ecomapp.ecomapp.services.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("user")
@Tag(name = "User Endpoints")
@Slf4j
public class UserController {

    @Autowired
    private UserService userService;
    @GetMapping("get-all")
    @PreAuthorize("hasAuthority('USER_DELETE')")
    @Operation(summary = "Get all user Details")
    public ResponseEntity<List<UserResponse>> getAllUser(){
        return userService.getAllUser();
    }

    @PostMapping("delete-user/{id}")
    @Operation(summary = "Delete user by Id")
    public ResponseEntity<?> deleteUser(@PathVariable Long id){
        return userService.deleteUser(id);
    }

    @PutMapping("update-user/{id}")
    @Operation(summary = "Update user by Id")
    public ResponseEntity<UserResponse> updateUser(@RequestBody UserRequest userRequest, @PathVariable Long id){
        return userService.updateUser(userRequest, id);
    }
}
