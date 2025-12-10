package com.spring.security.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.spring.security.entity.UserEntity;
import com.spring.security.repository.UserRepository;
import com.spring.security.service.CustomUserDetailsService;

@RestController
public class HelloController {
	
	 @Autowired
	    private UserRepository userRepo;

    @GetMapping("/hello/{id}")
    public Optional<UserEntity> hello(@PathVariable("id")Long id) {
    	
        return userRepo.findById(id);
    }
    
    
    
}
