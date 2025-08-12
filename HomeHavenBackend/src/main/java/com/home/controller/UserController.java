package com.home.controller;

import java.security.Principal;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.home.configuration.JwtUtil;

import com.home.dto.ChangePasswordDto;
import com.home.dto.ChangePhoneDto;
import com.home.entity.Users;
import com.home.enumm.Role;
import com.home.exceptionhandling.UserAlreadyExisted;
import com.home.repository.UserRepo;
import com.home.service.UserService;

@RestController
@CrossOrigin(allowCredentials = "true", origins = "http://localhost:5173",methods = {RequestMethod.DELETE,RequestMethod.PATCH,RequestMethod.GET,RequestMethod.POST
		,RequestMethod.PUT} , exposedHeaders = "*")
public class UserController
{
	
	@Autowired
	UserService service;
	
	@Autowired
	PasswordEncoder encoder;
	
	@Autowired
	AuthenticationManager auth;
	
	@Autowired
	JwtUtil jwtUtil;
	
	@Autowired
	UserRepo repo;
	
	@PostMapping("/register")
	public ResponseEntity<String> registerUser(@RequestBody Users user) 
	{
		user.setPassword(encoder.encode(user.getPassword()));
		user.setRole(Role.USER);
		Optional <Users> getuser=service.registerUser(user);
		return new ResponseEntity<String>("Registration Successful",HttpStatus.CREATED);
	}
	

	@PostMapping("/login")
	public ResponseEntity<String> userLogin(@RequestBody Users user ) 
	{
		System.out.println("LOLLLLLLL");
		auth.authenticate(new UsernamePasswordAuthenticationToken(user.getEmail(), user.getPassword()));
		
		return new ResponseEntity(jwtUtil.generateToken(user.getEmail()), HttpStatus.FOUND);
	}
	
	@PatchMapping("/changepassword")

	@PreAuthorize("hasAnyRole('ADMIN', 'USER')")
	public ResponseEntity<?> changePassword(@RequestBody ChangePasswordDto changepass,Principal p)
	{
		System.out.println(("alllllllllllll"));
		String email=p.getName();
		Users u=repo.findByEmail(email);
		System.out.println(changepass.getOldPass());
		System.out.println(encoder.encode("Gauri25@"));
		if((encoder.matches(changepass.getOldPass(), u.getPassword())))
		{
			u.setPassword(encoder.encode(changepass.getNewPass()));
			repo.save(u);
			return ResponseEntity.ok("passWord Change Successfully");
		}
		
		return new ResponseEntity<>("OLD Password Incorrect", HttpStatus.BAD_REQUEST);
		
	}
	@PatchMapping("/changephonenumber")
	@PreAuthorize("hasAnyRole('ADMIN', 'USER')")
	public ResponseEntity<?> changePhoneNumber(@RequestBody ChangePhoneDto changePhone,Principal p)
	{
		String email=p.getName();
		Users u=repo.findByEmail(email);
		u.setPhoneNumber(changePhone.getNewPhoneNumber());
		repo.save(u);
		return ResponseEntity.ok("Mobile Number Change SuccesFully");
	}
}
