package com.ecomapp.ecomapp.services;

import com.ecomapp.ecomapp.entity.User;
import com.ecomapp.ecomapp.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public ResponseEntity<List<User>> getAllUser(){
        List<User> users = userRepository.findAll();
        return new ResponseEntity<>(users, HttpStatus.OK);
    }

    public ResponseEntity<?> createUser(User user){
        userRepository.save(user);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
