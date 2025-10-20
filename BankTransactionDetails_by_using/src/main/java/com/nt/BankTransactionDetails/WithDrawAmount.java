package com.nt.BankTransactionDetails;

public class WithDrawAmount extends Transaction {

	public void process(int amount) {
		if (amount < b.balance && amount >=0 && amount<=490000) {
			System.out.println("Enter the Amount Withdraw:" + amount);
			b.balance = b.balance - amount;
			System.out.println("Remaining amount:" + b.getBalance());
		} else {
			System.out.println("if you want Transfer amount above the 50.000 please Cunsult  Nearest Bank");
            System.out.println("Transaction Failed: Deposit must be between 100 and 1,00,00,000 and a multiple of 100.");
		}
	}

}
