package com.shop.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shop.management.entity.Customer;


public interface CustomerRepository extends JpaRepository<Customer, Long> {
}