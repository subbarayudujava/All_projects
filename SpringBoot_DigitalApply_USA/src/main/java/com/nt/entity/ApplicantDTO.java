package com.nt.entity;

import java.time.Instant;

import lombok.Data;

@Data
public class ApplicantDTO {
	private Long custId;
	private String cFirstName;
	private String cLastName;
	private String custAddrs;
	private Double billAmt;
	private String email;
	private String mobile;
	private Instant createInid = Instant.now();
}
