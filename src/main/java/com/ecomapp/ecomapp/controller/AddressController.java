package com.ecomapp.ecomapp.controller;

import com.ecomapp.ecomapp.dto.addresses.AddressDto;
import com.ecomapp.ecomapp.services.AddressService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("address")
@Tag(name = "Address EndPoints")
public class AddressController {

    @Autowired
    private AddressService addressService;
    @PostMapping("add")
    @Operation(summary = "Add new Address")
    public ResponseEntity<AddressDto> addAddress(@RequestBody AddressDto addressDto){
        return addressService.addAddress(addressDto);
    }

    @PutMapping("update")
    @Operation(summary = "update Address")
    public ResponseEntity<AddressDto> updateAddress(@RequestBody AddressDto addressDto){
        Optional<AddressDto> result = addressService.updateAddress(addressDto);
        return result.map(dto -> new ResponseEntity<>(dto, HttpStatus.OK)).
                orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping("get")
    @Operation(summary = "Gell all address")
    public ResponseEntity<List<AddressDto>> getAllAddress(){
        return addressService.getAllAddress();
    }
}
