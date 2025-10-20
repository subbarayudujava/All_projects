package com.nt.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nt.entity.BalanceEntity;

@Repository
public interface BalanceRepository extends JpaRepository<BalanceEntity, Long> {

}
