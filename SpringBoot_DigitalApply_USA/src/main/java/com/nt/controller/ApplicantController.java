package com.nt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.nt.entity.ApplicantDTO;
import com.nt.entity.Customer;
import com.nt.service.CustomerService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/applicants")
public class ApplicantController {

    @Autowired
    private CustomerService custService;

    @GetMapping("/welcome")
    public List<Customer> welcome() {
        return custService.fetchAllCustomers();
    }

    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    public Customer createApplicant(@Valid @RequestBody ApplicantDTO create) {
        return custService.createCustomer(create);
    }
    

    @GetMapping("/home/{id}")
    public Customer home(@PathVariable Long id) {
        return custService.fetchCustomerById(id);
    }

    @PatchMapping("/update/{id}")
    public Customer updateApplicant(@PathVariable Long id, @Valid @RequestBody ApplicantDTO update) {
        return custService.updateCustomerById(id, update);
    }

    @DeleteMapping("/delete/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteApplicant(@PathVariable Long id) {
        custService.deleteCustomerById(id);
    }
}
