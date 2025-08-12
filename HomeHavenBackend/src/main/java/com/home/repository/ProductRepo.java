package com.home.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.home.entity.Product;

@Repository
public interface ProductRepo extends JpaRepository<Product, Long>
{

	Optional <Product> findByProductId(Long id);
	
	Optional<List<Product>> findAllByCategory(String category);

}
