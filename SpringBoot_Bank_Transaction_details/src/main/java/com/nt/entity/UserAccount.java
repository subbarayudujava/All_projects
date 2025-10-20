package com.nt.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "Bank_users")
public class UserAccount {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Size(max = 20, message = "Username Enter must be below 20 characters")
	@NotBlank(message = "Username is required")
	private String username;

	// @Pattern(regexp = "^[0-9]{10,12}$", message = "Account number must be 10-12
	// digits")
	@NotNull(message = "Account number is required")
	@Size(min = 10, max = 12, message = "Account number must be between 10 and 12 digits")
	@Column(unique = true, nullable = false)
	private String accountNumber;

	// @Pattern(regexp = "^[A-Za-z0-9]{8,10}$", message = "UserID must be 8-10
	// alphanumeric")
	@NotNull(message = "UserId is required")
	@Size(min = 8, max = 10, message = "UserId must be 8-10 characters")
	private String userId;

	private String userLocation;

	@Email(message = "Invalid email format")
//	@Value("${spring.mail.username}")
	private String userMailId;

	// @Pattern(regexp = "^[0-9]{10}$", message = "Mobile must be 10 digits")
	@NotNull(message = "Mobile number is required")
	@Size(min = 10, max = 10, message = "Mobile number must be 10 digits")
	private String userMobileNumber;

	@NotNull(message = "Balance is required")
	@DecimalMin(value = "0.0", inclusive = false, message = "Balance must be greater than zero")
	
	private Double balance;
	
}
