package com.ecomapp.ecomapp.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class AddressDto {
    private String house;
    private String street;
    private String city;
    private String state;
    private String country;
    private String zipCode;
}
