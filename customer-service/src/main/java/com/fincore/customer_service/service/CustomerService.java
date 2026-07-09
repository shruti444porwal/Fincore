package com.fincore.customer_service.service;

import com.fincore.customer_service.entity.Customer;
import com.fincore.customer_service.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    // Create a new customer
    public Customer createCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    // Get all customers
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    // Get customer by ID
    public Customer getCustomerById(UUID id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + id));
    }

    // Update KYC status
    public Customer updateKycStatus(UUID id, com.fincore.customer_service.entity.KycStatus status) {
        Customer customer = getCustomerById(id);
        customer.setKycStatus(status);
        return customerRepository.save(customer);
    }
}