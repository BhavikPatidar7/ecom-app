package com.ecomapp.ecomapp.services;

import com.ecomapp.ecomapp.dto.UserRequest;
import com.ecomapp.ecomapp.dto.UserResponse;
import com.ecomapp.ecomapp.entity.User;
import com.ecomapp.ecomapp.mapper.UserRequestResponseMapper;
import com.ecomapp.ecomapp.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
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

    public ResponseEntity<UserResponse> updateUser(UserRequest userRequest, Long id){
        User user = userRequestResponseMapper.mapUserRequestToUser(userRequest);
        Optional<User> userData = userRepository.findById(id);
        return userData.map(existionUser -> {
            existionUser.setUserName(user.getUserName());
            existionUser.setLastName(user.getLastName());
            userRepository.save(existionUser);
            return new ResponseEntity<>(userRequestResponseMapper.mapUserToUserResponse(user), HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

}
