package com.nt.service;

import com.nt.entity.UserAccount;

public interface TransactionService {
	
	String deposit(String accountNumber, Double amount);

	String transfer(String fromAccount, String toAccount, Double amount);
	
	public Iterable<UserAccount> getAllEmployees();// get all data at a time

	public String registerEmployee(UserAccount emp);// add the data by using first get mothod that method go into a post method
  	   
	   // update the data by using first get method that method go into a post method
	   UserAccount getEmployeeById(Long id);
	   
	   // update the data by using first get method that method go into a post method
	// String updateEmployee(Long id, UserAccount emp);   
	 
	   // update the data by using first get method that method go into a post method

	    String deleteEmployee(Long id);
}
