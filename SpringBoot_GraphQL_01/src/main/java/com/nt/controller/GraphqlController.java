package com.nt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import com.nt.entity.User;
import com.nt.repositoty.UserRepository;

@Controller
public class GraphqlController {

	@Autowired
	private UserRepository repository;

	@QueryMapping
	public List<User> getusers() {
		return repository.findAll();
	}
	
	@QueryMapping
	public User getUsers( @Argument Integer id) {
		return repository.findById(id).orElseThrow(()->new RuntimeException("These id not found"));

	}
	/*@MutationMapping
	public User saveuser(UserInput userinput) {
		User user=new User(null,userinput.getUsername(),userinput.getMailId(),userinput.getContratno(),userinput.getOrders());
		return repository.save(user);
	}*/

}
