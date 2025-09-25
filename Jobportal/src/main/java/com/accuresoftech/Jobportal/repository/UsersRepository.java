package com.accuresoftech.Jobportal.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.accuresoftech.Jobportal.entity.Users;

public interface UsersRepository extends JpaRepository<Users, Integer>
{

	
	 Optional<Users> findByEmail(String email);
	 
	 
}
