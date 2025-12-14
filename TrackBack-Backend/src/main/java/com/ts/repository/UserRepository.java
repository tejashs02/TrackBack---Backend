package com.ts.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ts.entity.User;
import com.ts.entity.User.Role;

public interface UserRepository extends JpaRepository<User, Long> {

	/*Used for authentication (JWT login)*/
	
	Optional<User> findByEmail(String email);
	
	/**
     * Used during registration to prevent duplicate accounts
     */
	
	boolean existsByEmail(String email);
	/**
     * Used by Admin dashboards / reports
     */
    List<User> findByRole(Role role);

    /**
     * Used for security & account checks
     */
    List<User> findByActive(boolean active);
}
