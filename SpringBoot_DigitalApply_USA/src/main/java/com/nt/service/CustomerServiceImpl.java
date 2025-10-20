package com.nt.service;

import java.util.List;

import org.apache.kafka.common.errors.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.nt.entity.ApplicantDTO;
import com.nt.entity.Customer;
import com.nt.repository.CustomerRepository;

@Service
public class CustomerServiceImpl implements CustomerService {

	@Autowired
	private CustomerRepository custRepo;

	@Autowired
	public KafkaTemplate<String, String> kafkaTemplate;

	public static final String Topic = "customer-topic";

	@Override
	public List<Customer> fetchAllCustomers() {

		return custRepo.findAll();
	}

	@Override
	public Customer createCustomer(ApplicantDTO create) {
		Customer cust = new Customer();
		String[] task = create.getCFirstName().split(" ", 2);
		cust.setCFirstName(task[0]);
		if (task.length > 1) {
			cust.setCLastName(task[1]);
		}
		cust.setEmail(create.getEmail());
		
		Customer savedCust = custRepo.save(cust);
		kafkaTemplate.send(Topic, "Customer Created with id: " + savedCust.getCustId());
		return savedCust;
	}

	@Override
	public Customer fetchCustomerById(Long id) {

		return custRepo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + id));
	}

	@Override
	public Customer updateCustomerById(Long id, ApplicantDTO update) {
		Customer existing = fetchCustomerById(id);

		existing.setEmail(update.getEmail());
		String[] task = update.getCFirstName().split(" ", 2);
		existing.setCFirstName(task[0]);
		if (task.length > 1) {
			existing.setCLastName(task[1]);
		}
		Customer updatedCust = custRepo.save(existing);
		kafkaTemplate.send(Topic, "Customer Updated with id: " + updatedCust.getCustId());
		return updatedCust;
	}

	@Override
	public void deleteCustomerById(Long id) {
		Customer existing = fetchCustomerById(id);
		custRepo.delete(existing);
		kafkaTemplate.send(Topic, "Customer Deleted with id: " + existing.getCustId());
	}

}
