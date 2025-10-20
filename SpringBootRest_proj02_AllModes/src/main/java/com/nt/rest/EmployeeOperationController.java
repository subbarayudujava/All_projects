package com.nt.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.PatchExchange;


@RestController
@RequestMapping("/all")
public class EmployeeOperationController {
	
	@GetMapping("/report")
	public ResponseEntity<String> getEmployee(){
		System.out.println("EmployeeOperationController.getEmployee()");
		return new ResponseEntity<String> ("Get_mode Request here",HttpStatus.OK);
	}
	@PostMapping("/insert")
	public ResponseEntity<String> insertEmployee(){
		System.out.println("EmployeeOperationController.insertEmployee()");
		return new ResponseEntity<String> ("post_mode Request here",HttpStatus.CREATED);
	}
	@DeleteMapping("/delete")
	public ResponseEntity<String> deleteEmployee(){
		System.out.println("EmployeeOperationController.deleteEmployee()");
		return new ResponseEntity<String> ("Delete_mode Request here",HttpStatus.OK);
	}
	@PutMapping("/update")
	public ResponseEntity<String> updateEmployee(){
		System.out.println("EmployeeOperationController.updateEmployee()");
		return new ResponseEntity<String> ("put_mode Request here",HttpStatus.OK);
	}
	@PatchExchange("/partial")
	public ResponseEntity<String> updateEmployePartial(){
		System.out.println("EmployeeOperationController.updateEmployePartial()");
		return new ResponseEntity<String> ("patch_mode Request here",HttpStatus.OK);
	}
	

}
