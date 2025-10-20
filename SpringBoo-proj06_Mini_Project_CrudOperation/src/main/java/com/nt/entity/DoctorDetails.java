package com.nt.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Lakshmi_Hospital")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DoctorDetails {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "Doc_Id")
	private Integer did;
	@Column(name = "Doc_Name", length = 20)
	private String dname;
	@Column(name = "Doc_specilazation", length = 20)
	private String specilazation;
	@Column(name = "IN_Come")
	private Double icome;
}
