package com.example.gradle.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.gradle.demo.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
