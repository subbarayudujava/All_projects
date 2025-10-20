package com.nt.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.model.Company;
import com.nt.model.Customer;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Set;

@RestController
// Base path for all endpoints in this controller
@RequestMapping("/api")
public class CompanyController {

	@GetMapping("/company")
	public ResponseEntity<Customer> showCompanyDetails() {
		// Create a sample Company object with nested data
		Customer cust = new Customer(1010, "Subbarayudu", "hyd", 899.09, new String[] { "red", "block" },
				List.of("Subbu", "Ravi", "ramu", "Rajesh", "yerroda", "thelloda"),
				Set.of(999898898l, 777777777l, 6666665656565l),
				Map.of("AadharCars", 8019288363918l, "VoterId", 909809880l),
				new Company(10109, "TCS", "HYD", "Java Developper"), LocalDateTime.now(), false);

		// Return the response with HTTP status OK
		return new ResponseEntity<Customer>(cust, HttpStatus.OK);
	}
}
