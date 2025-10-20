package com.nt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.entity.BalanceEntity;
import com.nt.service.BalanceService;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/banking")
public class BankingOperationController {

	@Autowired
	public BalanceService balanceService;

	@GetMapping("/balance")
	public Double getbalance() {
		return balanceService.getBalanace();
	}

	@PostMapping("/deposit/{amount}")

	public String deposit(@PathVariable Integer amount) {

		balanceService.depositAmount(amount);

		return "Deposited: " + amount;
	}

	@PostMapping("/withdraw/{id}/{amount}")
	public String withdrawAmount(@PathVariable Integer id, @PathVariable Double amount) {
	    // Call the service method to withdraw the amount for the given ID
	    balanceService.withdraAmount(id, amount);

	    return "Withdrawn Amount: " + amount + " for Account ID: " + id;
	}


	/*@PostMapping("/insert")
	public String insertAmount(@RequestParam("amount") Double amount) {
		return balanceService.insertAmount(amount);
	}
	*/

	@PostMapping("/insert")
	public String postMethodName(@RequestBody BalanceEntity entity) {
		
		String str = balanceService.insertAcoountDetails(entity);

		return str;
	}

}
