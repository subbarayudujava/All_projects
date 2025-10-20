package com.nt.entity;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "CUSTOMER_TAB")
@Data
public class Customer {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "cust_seq_gen")
	@SequenceGenerator(name = "cust_seq_gen", sequenceName = "cust_seq", initialValue = 1000, allocationSize = 1)
	private Long custId;
	@Column(nullable = false)
	private String cFirstName;
	@Column(nullable = false)
	private String cLastName;

	@Column(nullable = false, length = 100)
	private String custAddrs;
	@Column(nullable = false)
	private Double billAmt;
	@Column(nullable = false, unique = true)
	private String email;

	@Column(nullable = false, unique = true, length = 10)
	private String mobile;
	
     private Instant createInid=Instant.now();

}
