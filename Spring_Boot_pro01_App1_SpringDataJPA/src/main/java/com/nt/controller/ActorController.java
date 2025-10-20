package com.nt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.entity.ActorEntity;
import com.nt.service.ActorService;

@RestController
@RequestMapping("/actor")
public class ActorController {

	@Autowired
	public ActorService actorService;

	@PostMapping("/insertData")
	public String rigister(@RequestBody ActorEntity actor) {
		return actorService.registerActors(actor);

	}
}
