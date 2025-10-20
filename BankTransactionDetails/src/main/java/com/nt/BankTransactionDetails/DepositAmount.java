package com.nt.BankTransactionDetails;

public class DepositAmount extends Transaction {

	public void process(int amount) {
		if (amount >= 100 && amount <= 10000000 && amount % 100 == 0) {
			System.out.println("Depositing Amount: " + amount);
			b.balance = b.balance + amount;
			System.out.println("get total Amount():" + b.getBalance());
		} else {
			System.out.println("Transaction Failed: Deposit must be between 100 and 1,00,00,000 and a multiple of 100.");
		}
	}

}
