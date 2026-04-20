package com.naveen.jobportal.Controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.naveen.jobportal.Entity.User;
import com.naveen.jobportal.service.UserService;

@RestController
public class UserController {
	
	
	UserService service;

	public UserController(UserService service) {
		super();
		this.service = service;
	}
	
	@PostMapping("/register")
	public String register(@RequestBody User user) {
		return service.registerUser(user);
	}
}
