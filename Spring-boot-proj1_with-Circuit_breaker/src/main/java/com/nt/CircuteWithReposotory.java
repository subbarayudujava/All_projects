package com.nt;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nt.model.EntityWithCircute;
@Repository
public interface CircuteWithReposotory extends JpaRepository<EntityWithCircute, Integer> {

}
