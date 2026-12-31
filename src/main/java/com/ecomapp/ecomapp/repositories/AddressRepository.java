package com.ecomapp.ecomapp.repositories;

import com.ecomapp.ecomapp.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address, Long> {
}
