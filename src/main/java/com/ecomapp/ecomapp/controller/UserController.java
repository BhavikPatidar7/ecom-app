package com.ecomapp.ecomapp.controller;

import com.ecomapp.ecomapp.dto.user.UpdateUserRequest;

import com.ecomapp.ecomapp.dto.user.UserResponse;
import com.ecomapp.ecomapp.services.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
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
    @Operation(summary = "Get all user Details")
    //    @PreAuthorize("hasAuthority('USER_READ')")
    public ResponseEntity<List<UserResponse>> getAllUser(){
        return userService.getAllUser();
    }

    @GetMapping("profile")
    @Operation(summary = "Get user Profile")
    public ResponseEntity<UserResponse> getProfile(){
        return userService.getProfile();
    }

    @PostMapping("delete-user/{id}")
    @Operation(summary = "Delete user by Id")
    public ResponseEntity<?> deleteUser(@PathVariable Long id){
        return userService.deleteUser(id);
    }

    @PutMapping("update-user")
    @Operation(summary = "Update user by Id")
    public ResponseEntity<UserResponse> updateUser(@RequestBody UpdateUserRequest userRequest){
        return userService.updateUser(userRequest);
    }
}
