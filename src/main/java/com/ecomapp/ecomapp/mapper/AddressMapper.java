package com.ecomapp.ecomapp.mapper;

import com.ecomapp.ecomapp.dto.addresses.AddressDto;
import com.ecomapp.ecomapp.entity.Address;
import org.springframework.stereotype.Component;

@Component
public class AddressMapper {
    public Address mapAddressDtoToAddress(AddressDto addressDto){
        Address address = new Address();
        address.setFullName(addressDto.getFullName());
        address.setHouse(addressDto.getHouse());
        address.setStreet(addressDto.getStreet());
        address.setCity(addressDto.getCity());
        address.setState(addressDto.getState());
        address.setCountry(addressDto.getCountry());
        address.setZipCode(addressDto.getZipCode());
        return address;
    }

    public AddressDto mapAddressToAddressDto(Address address){
        AddressDto addressDto = new AddressDto();
        addressDto.setFullName(address.getFullName());
        addressDto.setHouse(address.getHouse());
        addressDto.setStreet(address.getStreet());
        addressDto.setCity(address.getCity());
        addressDto.setState(address.getState());
        addressDto.setCountry(address.getCountry());
        addressDto.setZipCode(address.getZipCode());
        addressDto.setDefault(address.isDefault());
        return addressDto;
    }
}
