package com.nt.repository;

import org.springframework.data.repository.CrudRepository;

import org.springframework.stereotype.Repository;

import com.nt.entity.ActorEntity;

@Repository
public interface ActorRepository extends CrudRepository<ActorEntity, Integer> {

}
