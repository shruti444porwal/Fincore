package com.fincore.customer_service.controller;

import com.fincore.customer_service.entity.Customer;
import com.fincore.customer_service.entity.KycStatus;
import com.fincore.customer_service.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    // Create a new customer
    @PostMapping
    public Customer createCustomer(@RequestBody Customer customer) {
        return customerService.createCustomer(customer);
    }

    // Get all customers
    @GetMapping
    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    // Get customer by ID
    @GetMapping("/{id}")
    public Customer getCustomerById(@PathVariable UUID id) {
        return customerService.getCustomerById(id);
    }

    // Update KYC status
    @PutMapping("/{id}/kyc")
    public Customer updateKycStatus(@PathVariable UUID id, @RequestBody KycStatus status) {
        return customerService.updateKycStatus(id, status);
    }
}