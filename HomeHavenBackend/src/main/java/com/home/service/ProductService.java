package com.home.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.home.dto.ProductDTO;
import com.home.entity.Product;
import com.home.repository.ProductRepo;

@Service
public class ProductService
{
	@Autowired
	ProductRepo productRepo;
	
	public Optional<Product> addProducts(Product product)
	{
		System.out.println("AAA RRHA HOOM ");
		//System.out.println(productRepo.save(product));
		return Optional.of(productRepo.save(product));
	}

	public Optional<List<ProductDTO>> getAllProducts()
	{
		List<ProductDTO> productDto=productRepo.findAll().stream().
				map(item->item.toProductDto()).collect(Collectors.toList());
		
		return Optional.of(productDto);
	}

	public Optional<List<Product>> searchBYCategory(String category) 
	{
		return productRepo.findAllByCategory(category);
		
	}

	public ProductDTO getProductById(Long productId)
	{
		
		return productRepo.findByProductId(productId).get().toProductDto();
	}
}
