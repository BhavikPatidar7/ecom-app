package com.ecomapp.ecomapp.services;

import com.ecomapp.ecomapp.dto.user.UpdateUserRequest;
import com.ecomapp.ecomapp.dto.user.UserResponse;
import com.ecomapp.ecomapp.entity.User;
import com.ecomapp.ecomapp.mapper.UserRequestResponseMapper;
import com.ecomapp.ecomapp.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;


@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserRequestResponseMapper userRequestResponseMapper;

    public ResponseEntity<List<UserResponse>> getAllUser(){
        List<User> users = userRepository.findAll();
        List<UserResponse> userResponses = users.stream().
                map(user -> userRequestResponseMapper.mapUserToUserResponse(user)).toList();
        return new ResponseEntity<>(userResponses, HttpStatus.OK);
    }

    public ResponseEntity<?> deleteUser(Long id){
        Optional<User> user = userRepository.findById(id);
        if(user.isPresent()){
            userRepository.deleteById(id);
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    public ResponseEntity<UserResponse> updateUser(UpdateUserRequest userRequest){
        String userName = Objects.requireNonNull(SecurityContextHolder.getContext().getAuthentication()).getName();
        User user = userRepository.findByUserName(userName);
        try {
            user.setFirstName((userRequest.getFirstName()));
            user.setLastName(userRequest.getLastName());
            user.setEmail(userRequest.getEmail().toLowerCase());
            user.setPhone(userRequest.getPhone());
            user.setProfileUrl(userRequest.getProfileUrl());
            userRepository.save(user);
            return new ResponseEntity<>(userRequestResponseMapper.mapUserToUserResponse(user), HttpStatus.OK);
        }catch(Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<UserResponse> getProfile(){
        try {
            String userName = Objects.requireNonNull(SecurityContextHolder.getContext().getAuthentication()).getName();
            User user = userRepository.findByUserName(userName);
            UserResponse userResponse = userRequestResponseMapper.mapUserToUserResponse(user);
            return new ResponseEntity<>(userResponse, HttpStatus.OK);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
