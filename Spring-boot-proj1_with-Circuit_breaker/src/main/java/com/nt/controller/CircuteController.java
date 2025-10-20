package com.nt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.nt.CircuteWithReposotory;
import com.nt.model.EntityWithCircute;

@RestController
public class CircuteController {
	
	@Autowired
	private CircuteWithReposotory repo;
	
	@GetMapping("/get")
	public List<EntityWithCircute> user(){
		return repo.findAll();
	}
	@PostMapping("/postuser")
	
	public EntityWithCircute getuser(@RequestBody EntityWithCircute user)
	{
		return repo.save(user);
	}
	@GetMapping("/")
	public String get() {
		return "this is the circute breaker";
	}
}
