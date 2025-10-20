package com.nt.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "student_parent_details")
public class StudentParentDetails {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "parentId")
	private Long parentId;
 
	@Size(max = 20, message = "Username Enter must be below 20 characters")
	@NotBlank(message = "Username is required")
	private String motherName;

	@Size(max = 40, message = "Username Enter must be below 20 characters")
	@NotBlank(message = "Username is required")
	private String fatherName;

	@NotBlank(message = "Father's mobile is required")
	@Size(min = 10, max = 10, message = "Mobile number must be exactly 10 digits")
	@Digits(integer = 10, fraction = 0, message = "Mobile number must be numeric")
	@Column(unique = false, nullable = false)
	private String fatherMobile;

 
	@NotNull(message = "adress is required")
	@Size(min = 10, max = 100, message = "Address must be between 10 and 100 characters")
	private String address;

	@Email(message = "Invalid email format")
	private String mailId; // parent email
}
