package com.example.gradle.demo.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.gradle.demo.entity.Customer;
import com.example.gradle.demo.repository.CustomerRepository;

@RestController
public class HelloController {

    private final CustomerRepository customerRepository;

    public HelloController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @GetMapping("/hello")
    public ResponseEntity<String> hello() {
        return ResponseEntity.ok("Hello World");
    }

    @PostMapping("/customers/create-data")
    public ResponseEntity<List<Customer>> createCustomerData() {
        List<Customer> customers = new ArrayList<>();

        for (int i = 1; i <= 10; i++) {
            customers.add(new Customer("Customer " + i, "customer" + i + "@example.com"));
        }

        List<Customer> savedCustomers = customerRepository.saveAll(customers);
        return ResponseEntity.ok(savedCustomers);
    }
}
