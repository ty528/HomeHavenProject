package com.home.controller;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.home.dto.OrderDto;
import com.home.service.OrderService;

@RestController
@CrossOrigin(allowCredentials = "true" , allowedHeaders = "*" , 
methods = {RequestMethod.DELETE,RequestMethod.GET,RequestMethod.PATCH,RequestMethod.POST} 
,originPatterns = "http://localhost:5173")
public class OrderController 
{
	@Autowired
	OrderService service;
	
	@PostMapping("/order")
	@PreAuthorize("hasAnyRole('USER' , 'ADMIN')")
	public ResponseEntity<?> placeOrder(@RequestParam Long addressId,Principal p)
	{
		if(service.placeOrder(addressId,p.getName()))
		{
			return ResponseEntity.ok("Order Placed SuccessFully");
		}
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Somethig Went Wrong");
	}
	
	@PostMapping("/placeorder")
	public ResponseEntity<?> placeOrderDirect(@RequestBody OrderDto orderDto,Principal p)
	{
		String email=p.getName();
		if(service.placeOrderDirect(orderDto,email))
		{
			return ResponseEntity.ok("Order Placed Succesfully");
		}
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Something Went Wrong");
	}
}
