package com.home.service;

import java.nio.file.OpenOption;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.home.dto.AddressDto;
import com.home.dto.AddressDto1;
import com.home.entity.Address;
import com.home.entity.Users;
import com.home.exceptionhandling.AddressAlreadyPresent;
import com.home.repository.AddressRepo;
import com.home.repository.OrderRepo;
import com.home.repository.UserRepo;

import jakarta.transaction.Transactional;

@Service
public class AddressService 
{

		@Autowired
		AddressRepo repo;
		
		@Autowired
		AddressRepo addressRepo;
		
		@Autowired
		OrderRepo orderRepo;
		
		@Autowired
		UserRepo userRepo;
		
		
		public Optional<AddressDto> addAddress(AddressDto add)
		{
			System.out.println("AAgya");
			System.out.println(add);
			System.out.println("AAgya");
			AddressDto temp=  repo.save(add.dtoToAddress()).toAddressDto();
			return Optional.of(temp);
		}

		public List<AddressDto1> getAllAddress(Long id)
		{
			return (repo.findByUserId(id));			
		}

		@Transactional
		public boolean deleteAddress(Long addressId) 
		{
			Address address=addressRepo.findByaddressID(addressId).get();
			
			Users user= address.getUser();
			
			address.setUser(null);
			addressRepo.save(address);
				repo.deleteByAddressID(addressId);
			return true;
		}
		
		
}
