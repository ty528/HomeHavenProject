package com.home.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.home.entity.Users;
import com.home.exceptionhandling.UserAlreadyExisted;
import com.home.repository.UserRepo;

@Service
public class UserService implements UserDetailsService
{

	@Autowired
	UserRepo repo;
	
	
	
	@Override
	public Users loadUserByUsername(String email) throws UsernameNotFoundException
	{
		System.out.println(repo.findByEmail(email));
		return repo.findByEmail(email);
	}

	public Optional<Users> registerUser(Users user) 
	{
		return Optional.of(repo.save(user));
	}

}
