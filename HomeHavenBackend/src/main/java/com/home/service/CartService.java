package com.home.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.home.dto.CartDto;
import com.home.dto.ProductDTO;
import com.home.dto.ProductDTO1;
import com.home.entity.Cart;
import com.home.entity.Product;
import com.home.repository.CartRepo;
import com.home.repository.ProductRepo;

import jakarta.transaction.Transactional;

@Service
public class CartService
{

	@Autowired
	CartRepo repo;
	
	@Autowired
	ProductRepo productRepo;

	public Cart addToCart(CartDto cartDto)
	{
			Product p=null;
			p= (productRepo.findByProductId(cartDto.getProductId())).get();
		 	return repo.save(cartDto.toCart(p));
	}
	
	//@Transactional
	public Optional<List<ProductDTO1>> getCartProducts(Long id)
	{
		//List<Product> p= new ArrayList<>();
		System.out.println("LOLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLL");
		List< List<ProductDTO1> > productDto=repo.findByUserId(id).get()
				.stream()
				.map(item -> item.toProductDTO1(item.getProducts(),item.getQty()))
				.collect(Collectors.toList());
		List< ProductDTO1 > temp=new ArrayList<>();
		for(List<ProductDTO1> data: productDto)
		{
			for(ProductDTO1 p: data)
			{
				temp.add(p);
			}
		}
		return Optional.of(temp);
		
	}

	
	
	
}
