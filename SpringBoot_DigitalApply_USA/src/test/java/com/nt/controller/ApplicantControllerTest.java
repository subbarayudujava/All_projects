package com.nt.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nt.entity.ApplicantDTO;
import com.nt.entity.Customer;
import com.nt.service.CustomerService;

@WebMvcTest(ApplicantController.class)
class ApplicantControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockBean
	private CustomerService custService;

	@Autowired
	private ObjectMapper objectMapper;

	@Test
	void testWelcome_fetchAllCustomers() throws Exception {
		Customer c1 = new Customer();
		c1.setCustId(1L);
		c1.setCFirstName("John");
		c1.setCLastName("Doe");
		c1.setEmail("john@example.com");

		List<Customer> customers = Arrays.asList(c1);
		Mockito.when(custService.fetchAllCustomers()).thenReturn(customers);

		mockMvc.perform(get("/applicants/welcome")).andExpect(status().isOk())
				.andExpect(jsonPath("$[0].cFirstName").value("John"))
				.andExpect(jsonPath("$[0].email").value("john@example.com"));
	}

	@Test
	void testCreateApplicant() throws Exception {
		ApplicantDTO dto = new ApplicantDTO();
		dto.setCFirstName("Alice Smith");
		dto.setEmail("alice@example.com");

		Customer saved = new Customer();
		saved.setCustId(10L);
		saved.setCFirstName("Alice");
		saved.setCLastName("Smith");
		saved.setEmail("alice@example.com");

		Mockito.when(custService.createCustomer(any(ApplicantDTO.class))).thenReturn(saved);

		mockMvc.perform(post("/applicants/create").contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(dto))).andExpect(status().isCreated())
				.andExpect(jsonPath("$.cFirstName").value("Alice"))
				.andExpect(jsonPath("$.email").value("alice@example.com"));
	}

	@Test
	void testHome_fetchCustomerById() throws Exception {
		Customer cust = new Customer();
		cust.setCustId(5L);
		cust.setCFirstName("Mark");
		cust.setCLastName("Taylor");
		cust.setEmail("mark@example.com");

		Mockito.when(custService.fetchCustomerById(5L)).thenReturn(cust);

		mockMvc.perform(get("/applicants/home/{id}", 5L)).andExpect(status().isOk())
				.andExpect(jsonPath("$.cFirstName").value("Mark"))
				.andExpect(jsonPath("$.email").value("mark@example.com"));
	}

	@Test
	void testUpdateApplicant() throws Exception {
		ApplicantDTO dto = new ApplicantDTO();
		dto.setCFirstName("Bob Marley");
		dto.setEmail("bob@example.com");

		Customer updated = new Customer();
		updated.setCustId(7L);
		updated.setCFirstName("Bob");
		updated.setCLastName("Marley");
		updated.setEmail("bob@example.com");

		Mockito.when(custService.updateCustomerById(eq(7L), any(ApplicantDTO.class))).thenReturn(updated);

		mockMvc.perform(patch("/applicants/update/{id}", 7L).contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(dto))).andExpect(status().isOk())
				.andExpect(jsonPath("$.cFirstName").value("Bob"))
				.andExpect(jsonPath("$.email").value("bob@example.com"));
	}

	@Test
	void testDeleteApplicant() throws Exception {
		Mockito.doNothing().when(custService).deleteCustomerById(3L);

		mockMvc.perform(delete("/applicants/delete/{id}", 3L)).andExpect(status().isNoContent());
	}
}
