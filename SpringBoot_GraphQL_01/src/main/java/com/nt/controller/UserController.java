package com.nt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.entity.User;
import com.nt.repositoty.UserRepository;

@RestController
@RequestMapping("/user")
public class UserController {

	@Autowired
	private UserRepository repository;

	
	
	@GetMapping("/all")
	public List<User> getAllUser(){
		
		return repository.findAll();
	}
	
	@PostMapping("/save")
	public User saveUser(@RequestBody User user) {
		return repository.save(user);
	}
	
	
	@GetMapping("/{id}")
	public User getByIdUser(@PathVariable Integer id) {
		return repository.findById(id).orElseThrow(()->new RuntimeException("These id not found"));
	}
}
