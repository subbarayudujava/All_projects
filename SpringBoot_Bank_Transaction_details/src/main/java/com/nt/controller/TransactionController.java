package com.nt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nt.entity.UserAccount;
import com.nt.service.TransactionService;

@RestController
@RequestMapping("/api/transaction")
public class TransactionController {

	@Autowired
	private TransactionService transactionService;

	@GetMapping("/getAllEmployees")
	public Iterable<UserAccount> getAllEmployees() {
		return transactionService.getAllEmployees();
	}

	@PostMapping("/deposit")
	public String deposit(@RequestParam String accountNumber, @RequestParam Double amount) {
		return transactionService.deposit(accountNumber, amount);
	}

	@PostMapping("/transfer")
	public String transfer(@RequestParam String fromAccount, @RequestParam String toAccount,
			@RequestParam Double amount) {
		return transactionService.transfer(fromAccount, toAccount, amount);
	}

	@PostMapping("/registerEmployee")
	public String registerEmployee(@RequestBody UserAccount emp) {
		return transactionService.registerEmployee(emp);
	}

}
