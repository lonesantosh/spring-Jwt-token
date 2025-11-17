package com.nt.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nt.model.Users;

public interface UsersRepo extends JpaRepository<Users, Long> {

	
	Optional<Users> findByUsername(String username);
}
