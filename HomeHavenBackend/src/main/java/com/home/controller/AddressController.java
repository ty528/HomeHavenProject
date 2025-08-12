package com.home.controller;

import java.security.Principal;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;

import com.home.dto.AddressDto;
import com.home.dto.AddressDto1;
import com.home.entity.Address;
import com.home.entity.Users;
import com.home.repository.UserRepo;
import com.home.service.AddressService;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@CrossOrigin(allowCredentials = "true", origins = "http://localhost:5173",methods = {RequestMethod.DELETE,RequestMethod.PATCH,RequestMethod.GET,RequestMethod.POST
		,RequestMethod.PUT} , exposedHeaders = "*")
public class AddressController 
{
	@Autowired
	AddressService service;
	
	
	@Autowired 
	UserRepo repo;
	
	@PostMapping("/addAddress")
	@PreAuthorize("hasAnyRole('USER', 'ADMIN')")
	public Optional<AddressDto> toAddAddress(@RequestBody AddressDto address,Principal p)
	{
		System.out.println(address.getMobileNo());
		String email=p.getName();
		System.out.println(email);
		Users u=repo.findByEmail(email);
		address.setUser(u);
		//System.out.println((address.getUser()));
		Optional<AddressDto> o= service.addAddress(address);
		return o;	
	}
	
	@GetMapping("/getAddress")
	@PreAuthorize("hasAnyRole('USER', 'ADMIN')")
	public ResponseEntity<?> getAllAddress(Principal p)
	{
		List<AddressDto1> l;
		Users u=repo.findByEmail(p.getName());
		
		l=service.getAllAddress(u.getId());
		
		return ResponseEntity.ok(l);	
	}
	
	
	@DeleteMapping("/deleteaddress")
	@PreAuthorize("hasAnyRole('USER' , 'ADMIN')")
	public ResponseEntity<?> deleteAddress(@RequestParam Long addressId ,Principal p)
	{
		String email=p.getName();
		if(service.deleteAddress(addressId))
		{
			return ResponseEntity.ok("ADDRESS DELETED SUCCESSFULLY");
		}
		return null;
	}
	
	
}
