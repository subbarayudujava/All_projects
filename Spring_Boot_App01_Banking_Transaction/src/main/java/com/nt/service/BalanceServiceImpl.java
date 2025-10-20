package com.nt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nt.entity.BalanceEntity;
import com.nt.repository.BalanceRepository;

@Service
public class BalanceServiceImpl implements BalanceService {

	@Autowired
	public BalanceRepository repository;

	@Transactional
	@Override
	public Double getBalanace() {
		return repository.findById(1L).orElse(new BalanceEntity()).getBalance();
	}

	@Transactional
	@Override
	public void depositAmount(Integer amount) {
		if (amount >= 100 && amount <= 10000000 && amount % 100 == 0) {
			BalanceEntity balance = repository.findById(1L).orElse(new BalanceEntity());
			balance.setBalance(balance.getBalance() + amount);
			repository.save(balance);
		} else {
			throw new IllegalArgumentException(
					"Transaction Failed: Deposit must be between 100 and 10,000,000 and a multiple of 100.");
		}

	}
//-----------------------------------------------------------------------------
	/*Override
	public String withdrawAmount(int accountId, int amount) {
	    Balance balance = balanceRepository.findById(accountId).orElse(null);
	
	    if (balance == null || balance.getBalance() < amount || amount < 0 || amount > 490000) {
	        return "Transaction Failed: Insufficient Balance or Invalid Amount.";
	    } else {
	        balance.setBalance(balance.getBalance() - amount);
	        balanceRepository.save(balance);
	        return "Withdrawn Amount: " + amount + ". Remaining Balance: " + balance.getBalance();
	    }
	}*/

//-------------------------------------------------------------------------------
	@Transactional
	@Override
	public void withdraAmount(Integer id,Double amount) {
		BalanceEntity balance = repository.findById(1L).orElseThrow();
		if (amount > 0 && amount < balance.getBalance()) {
			balance.setBalance(balance.getBalance() - amount);
			repository.save(balance);
		} else {
			throw new IllegalArgumentException("Invalid withdrawal amount.");
		}
	}

	@Override
	public Boolean verifyPin(Integer pinNo) {
		return switch (pinNo) {
		case 1111, 2222, 3333, 4444, 5555 -> true;
		default -> false;
		};

	}

	/*@Transactional
	@Override
	public String insertAmount(Double amount) {
		BalanceEntity balance = new BalanceEntity();
		balance.setBalance(amount);
		repository.save(balance);
		return "Amount " + amount + " inserted successfully!";
	}
	*/
	@Override
	public String insertAcoountDetails(BalanceEntity entity) {
		repository.save(entity);
		return "Account_details is save in the database"+entity;
	}
	
}
