package com.home.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.home.dto.AddressDto;
import com.home.dto.AddressDto1;
import com.home.entity.Address;

@Repository
public interface AddressRepo extends JpaRepository<Address, Long> 
{

	List<AddressDto1> findByUserId(Long id);
	Optional< Address > findByaddressID(Long id);
	void deleteByAddressID(Long addressId);
}
