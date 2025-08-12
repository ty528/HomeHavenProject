package com.home.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.home.dto.CartDto;
import com.home.entity.Cart;
import com.home.entity.Product;

@Repository
public interface CartRepo extends JpaRepository<Cart, Long>
{
	@Query("SELECT c FROM Cart c JOIN FETCH c.products WHERE c.user.id = :id")
	Optional<List<Cart>> findByUserId(@Param("id") Long id);
	
	//Product findByCartID(Long id);

	
	
}
