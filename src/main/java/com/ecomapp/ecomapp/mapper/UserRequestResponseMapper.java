package com.ecomapp.ecomapp.mapper;

import com.ecomapp.ecomapp.dto.AddressDto;
import com.ecomapp.ecomapp.dto.LoginUserRequest;
import com.ecomapp.ecomapp.dto.UserRequest;
import com.ecomapp.ecomapp.dto.UserResponse;
import com.ecomapp.ecomapp.entity.Address;
import com.ecomapp.ecomapp.entity.User;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class UserRequestResponseMapper {
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    public User mapUserRequestToUser(UserRequest userRequest){
        User user = new User();
        user.setUserName(userRequest.getUserName());
        user.setFirstName(userRequest.getFirstName());
        user.setLastName(userRequest.getLastName());
        user.setPassword(passwordEncoder.encode(userRequest.getPassword()));
        user.setEmail(userRequest.getEmail());
        user.setPhone(userRequest.getPhone());
        if(userRequest.getAddress() != null){
            Address address = new Address();
            address.setHouse(userRequest.getAddress().getHouse());
            address.setStreet(userRequest.getAddress().getStreet());
            address.setCity(userRequest.getAddress().getCity());
            address.setState(userRequest.getAddress().getState());
            address.setCountry(userRequest.getAddress().getCountry());
            address.setZipCode(userRequest.getAddress().getZipCode());
            user.setAddress(address);
        }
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
        if(user.getAddress() != null){
            AddressDto addressDto = new AddressDto();
            addressDto.setHouse(user.getAddress().getHouse());
            addressDto.setStreet(user.getAddress().getStreet());
            addressDto.setCity(user.getAddress().getCity());
            addressDto.setState(user.getAddress().getState());
            addressDto.setCountry(user.getAddress().getCountry());
            addressDto.setZipCode(user.getAddress().getZipCode());
            userResponse.setAddress(addressDto);
        }
        return userResponse;
    }
}
