package com.ecomapp.ecomapp.mapper;

import com.ecomapp.ecomapp.dto.user.LoginUserRequest;
import com.ecomapp.ecomapp.dto.user.UserRequest;
import com.ecomapp.ecomapp.dto.user.UserResponse;
import com.ecomapp.ecomapp.entity.User;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class UserRequestResponseMapper {
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    public User mapUserRequestToUser(UserRequest userRequest){
        User user = new User();
        user.setUserName(userRequest.getUserName().toLowerCase());
        user.setFirstName(userRequest.getFirstName());
        user.setLastName(userRequest.getLastName());
        user.setPassword(passwordEncoder.encode(userRequest.getPassword()));
        user.setEmail(userRequest.getEmail().toLowerCase());
        user.setPhone(userRequest.getPhone());
        user.setProfileUrl(userRequest.getProfileUrl());
        return user;
    }
    public User mapLoginUserRequestToUser(LoginUserRequest loginUserRequest){
        User user = new User();
        user.setUserName(loginUserRequest.getUserName());
        user.setPassword(loginUserRequest.getPassword());
        return user;
    }

    public UserResponse mapUserToUserResponse(User user){
        UserResponse userResponse = new UserResponse();
        userResponse.setUserName(user.getUserName());
        userResponse.setFirstName(user.getFirstName());
        userResponse.setLastName(user.getLastName());
        userResponse.setEmail(user.getEmail());
        userResponse.setPhone(user.getPhone());
        userResponse.setActive(user.isActive());
        userResponse.setProfileUrl(user.getProfileUrl());
        return userResponse;
    }
}
