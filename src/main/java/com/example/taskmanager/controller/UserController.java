package com.example.taskmanager.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.example.taskmanager.security.JwtUtil;

import com.example.taskmanager.model.User;
import com.example.taskmanager.repository.UserRepository;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public User register(@RequestBody User user) 
    {
        String encryptedPassword =passwordEncoder.encode(user.getPassword());user.setPassword(encryptedPassword);
        return userRepository.save(user);
    }
    
    @PostMapping("/login")
    public String login(@RequestBody User user) 
    {

    	User existingUser = userRepository.findByUsername(user.getUsername());

    	if (existingUser == null) 	
    	{
    		return "INVALID USERNAME";
    	}

    	boolean match = passwordEncoder.matches(user.getPassword(), existingUser.getPassword());
	
	    if (match) 
	    {
	        String token = JwtUtil.generateToken(existingUser.getUsername());
	        return token;
	    } 
	    else
	    {
	        return "WRONG PASSWORD";
	    }
    }
}
