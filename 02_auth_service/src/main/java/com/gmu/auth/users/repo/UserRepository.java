package com.gmu.auth.users.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gmu.auth.users.entity.Users;




public interface UserRepository extends JpaRepository<Users, Long> {

	
	boolean existsByEmail(String email);
	
	
	Optional<Users> findByEmpId(String empId);
	
	
	Optional<Users> findByEmail(String email);
	
	
}
