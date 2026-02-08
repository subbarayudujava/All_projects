package com.nt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nt.entity.PaymentRequest;

public interface CustomerRepository extends JpaRepository<PaymentRequest, String> {

}
