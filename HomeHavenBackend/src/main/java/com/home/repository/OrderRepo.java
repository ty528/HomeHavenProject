package com.home.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;

import com.home.entity.Address;
import com.home.entity.Orders;

@Repository
public interface OrderRepo extends JpaRepository<Orders, Long> 
{

	//boolean findAllByAdd(Long adrressID);

	//int findByAddaddressID(Address add);

	//int findByAddress(Address add);

/*	//@Modifying
	@Query("select count(o) from Orders o where o.add.addressID= :addressId")
	int findByAddress(@Param("addressId") Long addressId);
	*/
	
	
	
}
