package com.nt.BankTransactionDetails;

import java.util.Scanner;

public class App {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int count = 0;
		abc: while (true) {
			System.out.println("Hi Grand  Welcome to My ATM....");
			System.out.println("Please Enter the Pino");
			int pino = sc.nextInt();
			CheckPinNo cp = new CheckPinNo();
			boolean k = cp.verify(pino);
			if (k) {
				System.out.println("====Enter the Choice====");
				System.out.println("1.withdraw\n2.Deposit");
				int choice = sc.nextInt();
				switch (choice) {
				case 1:
					System.out.println("Enter the amount to withdraw");
					int a1 = sc.nextInt();
					if (a1 >= 0 && a1 % 100 == 0) {
						WithDrawAmount withdra = new WithDrawAmount();
						withdra.process(a1);
					} // close if with withdraw
					else {
						System.out.println("Invalid Amount....");
						System.out.println("Please enter the above 100 or 500");
					} // close else
					break abc;
				case 2:
					System.out.println("Enter the Amount to Deposit::");
					int deposit = sc.nextInt();
					if (deposit > 0 && deposit % 100 == 0) {
						DepositAmount da = new DepositAmount();
						da.process(deposit);

					} // if close deposit
					else {
						System.out.println("Please deposit at least above 100 or 500");
					} // deposit close
					break abc;
				default:

					System.out.println("Invalid choice.....");
					System.out.println("Please enter the Valied choice");
					break abc;
				}// close switch case
			} // close if
			else {
				System.out.println("Invalid pinNo:");
				count++;
			}
			if (count == 5) {
				System.out.println("Transaction failure are Limit Complte Try to take tommorow");
				break abc;
			}
		} // close
	}
}
