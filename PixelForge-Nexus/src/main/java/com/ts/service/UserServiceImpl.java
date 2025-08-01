package com.ts.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ts.entity.Role;
import com.ts.entity.User;
import com.ts.repository.IUserRepository;

@Service

public class UserServiceImpl implements IUserService {

	@Autowired
	private  IUserRepository userRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	@Override
	public User registerUser(User user) {
		user.setPassword(passwordEncoder.encode(user.getPassword()));
	
		return userRepository.save(user);
	}

	@Override
	public User findByUsername(String username) {
		
		return userRepository.findByUsername(username).orElse(null);
	}

	@Override
	public User updateUserRole(Long userId, String newRole, User currentUser) {

	    // ✅ 1. Only ADMIN can update roles
	    if (currentUser.getRole() != Role.ADMIN) {
	        throw new RuntimeException("Only admins can update user roles");
	    }

	    // ✅ 2. Prevent admin from changing their own role
	    if (currentUser.getId().equals(userId)) {
	        throw new RuntimeException("Admins cannot change their own role");
	    }

	    User user = userRepository.findById(userId)
	            .orElseThrow(() -> new RuntimeException("User not found"));

	    try {
	        Role role = Role.valueOf(newRole.toUpperCase());
	        user.setRole(role);
	        return userRepository.save(user);
	    } catch (IllegalArgumentException e) {
	        throw new RuntimeException("Invalid role: " + newRole);
	    }
	}


	@Override
	public void changePassword(User user, String oldPassword, String newPassword) {
		if (!passwordEncoder.matches(oldPassword, user.getPassword())) {
	        throw new RuntimeException("Old password is incorrect");
	    }

	    user.setPassword(passwordEncoder.encode(newPassword));
	    userRepository.save(user);
		
	}

	@Override
	public List<User> getAllUsers() {
		 return userRepository.findAll();
	}

	@Override
	public User findById(Long id) {
	    return userRepository.findById(id)
	            .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
	}



}
