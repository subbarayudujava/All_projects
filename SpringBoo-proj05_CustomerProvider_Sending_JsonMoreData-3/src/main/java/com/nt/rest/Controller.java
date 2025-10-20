package com.nt.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nt.model.Customer;

@RestController
@RequestMapping("/all")
public class Controller {

	@PostMapping("/report")
	public ResponseEntity<String> register(@RequestBody Customer customer, @RequestParam("cno") int cno) {
		// TODO: process POST request
		System.out.println("Controller.register()" + customer + "......" + cno);
		return new ResponseEntity<String>(customer + "" + cno, HttpStatus.CREATED);
	}

	// Request Param Example here
	@GetMapping("/path")
	public String getMethodName(@RequestParam("sno") int no, @RequestParam("name") String name) {
		return no + "" + name;
	}

	// poth varible Example
	@GetMapping("/path1/{sno}/{sname}")
	public String getReportData(@PathVariable("sno") int no, @PathVariable("sname") String name) {
		return no + "" + name;
	}

}
