package com.naveen.jobportal.service;

import org.springframework.stereotype.Service;

import com.naveen.jobportal.Entity.User;
import com.naveen.jobportal.Repository.UserRepository;

@Service
public class UserService {
	
	UserRepository userRepo;

	public UserService(UserRepository userRepo) {
		super();
		this.userRepo = userRepo;
	}
	
	
	// registerUser 
	
	public String  registerUser(User user) {
		userRepo.save(user);
		return "Register successfully";
	}
	
}
