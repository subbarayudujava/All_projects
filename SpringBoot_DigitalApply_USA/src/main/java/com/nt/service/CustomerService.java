package com.nt.service;

import java.util.List;

import com.nt.entity.ApplicantDTO;
import com.nt.entity.Customer;

public interface CustomerService {

	public List<Customer> fetchAllCustomers();

	public Customer createCustomer(ApplicantDTO create);

	public Customer fetchCustomerById(Long id);

	public Customer updateCustomerById(Long id, ApplicantDTO update);

	public void deleteCustomerById(Long id);

}
