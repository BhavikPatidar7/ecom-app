package com.ecomapp.ecomapp.services;

import com.ecomapp.ecomapp.dto.addresses.AddressDto;
import com.ecomapp.ecomapp.entity.Address;
import com.ecomapp.ecomapp.entity.CustomUserDetails;
import com.ecomapp.ecomapp.entity.User;
import com.ecomapp.ecomapp.mapper.AddressMapper;
import com.ecomapp.ecomapp.repositories.AddressRepository;
import com.ecomapp.ecomapp.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AddressService {

    private final AddressMapper addressMapper;
    private final UserRepository userRepository;
    private final AddressRepository addressRepository;
    public ResponseEntity<AddressDto> addAddress(AddressDto addressDto){
        try {
            Address address = addressMapper.mapAddressDtoToAddress(addressDto);
            User user = userRepository.findByUserName(Objects.requireNonNull(SecurityContextHolder.getContext().getAuthentication()).getName());
            address.setUser(user);
            addressDto.setId(addressRepository.save(address).getId());
            return new ResponseEntity<>(addressDto, HttpStatus.CREATED);
        }catch (Exception e){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }


    public Optional<AddressDto> updateAddress(AddressDto addressDto) {
        Optional<Address> address = addressRepository.findById(addressDto.getId());
        if(address.isPresent()){
             return address.map(existingAddress -> {
                existingAddress.setFullName(addressDto.getFullName());
                existingAddress.setHouse(addressDto.getHouse());
                existingAddress.setStreet(addressDto.getStreet());
                existingAddress.setCity(addressDto.getCity());
                existingAddress.setState(addressDto.getState());
                existingAddress.setCountry(addressDto.getCountry());
                existingAddress.setZipCode(addressDto.getZipCode());
                addressRepository.save(existingAddress);
                return addressMapper.mapAddressToAddressDto(existingAddress);
            });
        }
        return Optional.empty();
    }

    public ResponseEntity<List<AddressDto>> getAllAddress() {
        CustomUserDetails userDetails = (CustomUserDetails) Objects.requireNonNull(SecurityContextHolder.getContext().getAuthentication()).getPrincipal();
        assert userDetails != null;
        List<AddressDto> addresses = addressRepository.findByUserId(userDetails.getUserId()).stream().
                map(addressMapper::mapAddressToAddressDto).collect(Collectors.toList());

        return new ResponseEntity<>(addresses, HttpStatus.OK);
    }
}
