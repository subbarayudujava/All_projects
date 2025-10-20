package com.nt.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name = "Banking_app1")
@AllArgsConstructor
@NoArgsConstructor

public class BalanceEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long accountId;// Assume every account has a unique ID
	private String holderName;
	private Integer pinNo;
	private String location;
	private Double balance;
	private String mailId;

}
