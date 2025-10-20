package com.nt.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "Actor_Details")
public class ActorEntity {
	@Column(name = "Actor_id")
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	private Integer aid;
	@Column(name = "Actor_Name", length = 20)
	private String aname;
	@Column(name = "Actor_category", length = 20)
	private String category;
	@Column(name = "Actor_addr", length = 20)
	private String addr;
	@Column(name = "Actor_phoneNumber")
	private Long phoneNumber;

}
