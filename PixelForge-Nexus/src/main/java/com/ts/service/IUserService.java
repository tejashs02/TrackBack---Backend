package com.ts.service;

import java.util.List;

import com.ts.entity.User;

public interface IUserService {
	User registerUser(User user);

	User findByUsername(String username);
	User updateUserRole(Long userId, String newRole, User currentUser);
	void changePassword(User user, String oldPassword, String newPassword);
	List<User> getAllUsers();

	User findById(Long leadId); 

}
