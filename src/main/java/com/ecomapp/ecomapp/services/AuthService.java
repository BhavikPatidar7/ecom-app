package com.ecomapp.ecomapp.services;

import com.ecomapp.ecomapp.dto.user.LoginUserRequest;
import com.ecomapp.ecomapp.dto.user.UserRequest;
import com.ecomapp.ecomapp.entity.User;
import com.ecomapp.ecomapp.enums.Role;
import com.ecomapp.ecomapp.mapper.UserRequestResponseMapper;
import com.ecomapp.ecomapp.repositories.UserRepository;
import com.ecomapp.ecomapp.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;


@Service
public class AuthService {

    @Autowired
    private UserRequestResponseMapper userRequestResponseMapper;
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserDetailServiceImpl userDetailService;

    @Autowired
    private JwtUtils jwtUtils;

    public ResponseEntity<?> createUser(UserRequest userRequest){
        if(userRepository.existsByUserName(userRequest.getUserName())){
            return new ResponseEntity<>("User Name already Exists", HttpStatus.BAD_REQUEST);
        }
        try {
            User user = userRequestResponseMapper.mapUserRequestToUser(userRequest);
            user.setRoles(Role.CUSTOMER);
            user.setActive(true);
            user.setAccountNonLocked(false);
            userRepository.save(user);
            return new ResponseEntity<>(userRequestResponseMapper.mapUserToUserResponse(user), HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Failed to create account.",HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<String> login(LoginUserRequest loginUserRequest){
        User user = userRequestResponseMapper.mapLoginUserRequestToUser(loginUserRequest);
        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUserName(), user.getPassword()));
            UserDetails userDetails = userDetailService.loadUserByUsername(user.getUserName());
            String jwt = jwtUtils.generateToken(userDetails.getUsername());
            return new ResponseEntity<>(jwt, HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>("Failed to login", HttpStatus.UNAUTHORIZED);
        }
    }


}
