package com.nt.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.contains;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.apache.kafka.common.errors.ResourceNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.kafka.core.KafkaTemplate;

import com.nt.entity.ApplicantDTO;
import com.nt.entity.Customer;
import com.nt.repository.CustomerRepository;

class CustomerServiceImplTest {

    @Mock
    private CustomerRepository custRepo;

    @Mock
    private KafkaTemplate<String, String> kafkaTemplate;

    @InjectMocks
    private CustomerServiceImpl customerService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    // -----------------------------
    // fetchAllCustomers()
    // -----------------------------
    @Test
    void testFetchAllCustomers_ReturnsList() {
        Customer c1 = new Customer();
        c1.setCustId(1L);
        c1.setCFirstName("John");

        Customer c2 = new Customer();
        c2.setCustId(2L);
        c2.setCFirstName("Alice");

        when(custRepo.findAll()).thenReturn(Arrays.asList(c1, c2));

        List<Customer> result = customerService.fetchAllCustomers();

        assertEquals(2, result.size());
        assertEquals("John", result.get(0).getCFirstName());
        assertEquals("Alice", result.get(1).getCFirstName());
        verify(custRepo, times(1)).findAll();
    }

    // -----------------------------
    // createCustomer()
    // -----------------------------
    @Test
    void testCreateCustomer_SavesAndSendsKafkaMessage() {
        ApplicantDTO dto = new ApplicantDTO();
        dto.setCFirstName("John");
        dto.setCLastName("Doe");
        dto.setEmail("john@example.com");

        Customer saved = new Customer();
        saved.setCustId(101L);
        saved.setCFirstName("John");
        saved.setCLastName("Doe");
        saved.setEmail("john@example.com");

        // Handle both save calls
        when(custRepo.save(any(Customer.class)))
            .thenReturn(saved)   // first save
            .thenReturn(saved);  // second save

        Customer result = customerService.createCustomer(dto);

        assertEquals("John", result.getCFirstName());
        assertEquals("Doe", result.getCLastName());
        assertEquals("john@example.com", result.getEmail());

        // repo.save() is called twice in your service
        verify(custRepo, times(2)).save(any(Customer.class));

        // Kafka message verification
        verify(kafkaTemplate, times(1))
            .send(eq(CustomerServiceImpl.Topic), contains("Customer Created"));
    }

    // -----------------------------
    // fetchCustomerById()
    // -----------------------------
    @Test
    void testFetchCustomerById_Found() {
        Customer cust = new Customer();
        cust.setCustId(200L);
        cust.setCFirstName("Alice");

        when(custRepo.findById(200L)).thenReturn(Optional.of(cust));

        Customer result = customerService.fetchCustomerById(200L);

        assertEquals("Alice", result.getCFirstName());
        verify(custRepo, times(1)).findById(200L);
    }

    @Test
    void testFetchCustomerById_NotFound_ThrowsException() {
        when(custRepo.findById(999L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> customerService.fetchCustomerById(999L));
    }

    // -----------------------------
    // updateCustomerById()
    // -----------------------------
    @Test
    void testUpdateCustomerById_Success() {
        ApplicantDTO dto = new ApplicantDTO();
        dto.setCFirstName("Bob Marley");
        dto.setEmail("bob@example.com");

        Customer existing = new Customer();
        existing.setCustId(300L);
        existing.setCFirstName("Old");
        existing.setCLastName("Name");
        existing.setEmail("old@mail.com");

        when(custRepo.findById(300L)).thenReturn(Optional.of(existing));
        when(custRepo.save(any(Customer.class))).thenReturn(existing);

        Customer result = customerService.updateCustomerById(300L, dto);

        assertEquals("Bob", result.getCFirstName());
        assertEquals("Marley", result.getCLastName());
        assertEquals("bob@example.com", result.getEmail());

        verify(custRepo, times(1)).save(existing);
        verify(kafkaTemplate, times(1))
            .send(eq(CustomerServiceImpl.Topic), contains("Customer Updated"));
    }

    // -----------------------------
    // deleteCustomerById()
    // -----------------------------
    @Test
    void testDeleteCustomerById_Success() {
        Customer existing = new Customer();
        existing.setCustId(400L);

        when(custRepo.findById(400L)).thenReturn(Optional.of(existing));

        customerService.deleteCustomerById(400L);

        verify(custRepo, times(1)).delete(existing);
        verify(kafkaTemplate, times(1))
            .send(eq(CustomerServiceImpl.Topic), contains("Customer Deleted"));
    }

    @Test
    void testDeleteCustomerById_NotFound_ThrowsException() {
        when(custRepo.findById(500L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> customerService.deleteCustomerById(500L));

        verify(custRepo, never()).delete(any());
        verify(kafkaTemplate, never()).send(any(), any());
    }
}
