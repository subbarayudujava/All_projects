package com.nt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.ActorEntity;
import com.nt.repository.ActorRepository;

@Service
public class ActorServiceImpl implements ActorService {

	@Autowired
	public ActorRepository repository;

	@Override
	public String registerActors(ActorEntity actor) {
		ActorEntity entity = repository.save(actor);
		return "Saved the Actor details";
	}
}
