package com.home.controller;

import java.security.Principal;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.home.dto.CartDto;
import com.home.dto.ProductDTO;
import com.home.dto.ProductDTO1;
import com.home.entity.Cart;
import com.home.entity.Product;
import com.home.entity.Users;
import com.home.repository.ProductRepo;
import com.home.repository.UserRepo;
import com.home.service.CartService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@CrossOrigin(allowCredentials = "true", exposedHeaders = "*" , methods = {RequestMethod.DELETE,RequestMethod.GET,RequestMethod.PUT,RequestMethod.POST}
,originPatterns = "http://localhost:5173")
public class CartController
{
	@Autowired
	CartService service;
	
	
	
	@Autowired
	UserRepo repo;
	@PostMapping("/addtocart")
	@PreAuthorize("hasAnyRole('ADMIN','USER')")
	public ResponseEntity<?> addToCart(@RequestBody CartDto cartDto,Principal principal)
	{	
		//System.out.println(cartDto.getProduct().getProductId());
		String email=null;
		email=principal.getName();
		Users user=repo.findByEmail(email);
		System.out.println(cartDto.getProductId());
		cartDto.setUser(user);
		//cartDto.setProduct((productRepo.findById(cartDto.getProduct().getProductId())).get());
		return ResponseEntity.ok(service.addToCart(cartDto));
		
		
		//return null;
	}
	
	@GetMapping("/cartproduct")
	@PreAuthorize("hasAnyRole('USER' , 'ADMIN')")
	public ResponseEntity<?> getCartProduct(Principal p)
	{
		String email=p.getName();
		Users u=repo.findByEmail(email);
		Optional<List <ProductDTO1>> result=service.getCartProducts(u.getId());
		
		//service.getcartQty(u.getId());
		
		if(result.isEmpty())
		{
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		}
		
		return ResponseEntity.ok(result);
	}
	
	
}
