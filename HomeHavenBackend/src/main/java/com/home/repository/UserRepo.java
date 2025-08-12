package com.home.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.home.entity.Users;

@Repository
public interface UserRepo extends JpaRepository<Users, Long>
{

	Users findByEmail(String email);
	//UsersfindBy

}
