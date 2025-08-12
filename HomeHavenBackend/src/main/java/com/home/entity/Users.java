
package com.home.entity;


import java.security.Permission;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import com.home.enumm.Role;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class
, property ="id"
)
public class Users implements UserDetails 
{ 
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Long id;
	
	@Column(nullable = false)
	String name;
	
	@Column(nullable = false ,unique = true)
	String email;
	
	@Column(nullable = false,updatable = true)
	String password;
	
	@Column(nullable = false , unique = true)
	String phoneNumber;
	
	@Enumerated(EnumType.STRING)
	Role role;
	
	
	@OneToMany(mappedBy = "user" ,orphanRemoval = true ,cascade = CascadeType.ALL)
	@JsonIgnore
	List < Address > address;
	
	@OneToMany(mappedBy = "user" , cascade = CascadeType.ALL , orphanRemoval = true)
	@JsonIgnore
	List< Cart >  cart;
	
	@OneToMany(mappedBy = "user" ,cascade = CascadeType.ALL , orphanRemoval = true)
	@JsonIgnore
	List< Orders > orders;
	



	public List<Orders> getOrders() {
		return orders;
	}



	public void setOrders(List<Orders> orders) {
		this.orders = orders;
	}



	public List<Cart> getCart() {
		return cart;
	}



	public void setCart(List<Cart> cart) {
		this.cart = cart;
	}



	public List<Address> getAddress() {
		return address;
	}



	public void setAddress(List<Address> address) {
		this.address = address;
	}



	public Users()
	{
		
	}

	

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	
	@Override
	public String toString() {
		return "Users [id=" + id + ", name=" + name + ", email=" + email + ", password=" + password + ", phoneNumber="
				+ phoneNumber + ", role=" + role + "]";
	}

	

	
	public Role getRole() {
		return role;
	}

	public void setRole(Role role) {
		this.role = role;
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		Set<SimpleGrantedAuthority> authority=new HashSet<>();
		authority.add(new SimpleGrantedAuthority("ROLE_"+role.name()));
		authority.addAll
		(role.getPermission().stream().map(Permission-> new SimpleGrantedAuthority(Permission.name()))
		.collect(Collectors.toSet()));
		
		
		return authority;
	}

	@Override
	public String getUsername() {
		
		return this.email;
	}
	
}
