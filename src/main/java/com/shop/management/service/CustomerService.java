package com.shop.management.service;

import com.shop.management.entity.Customer;
import com.shop.management.exception.ResourceNotFoundException;
import com.shop.management.repository.CustomerRepository;
import org.springframework.stereotype.Service;


import java.util.List;


@Service
public class CustomerService {
private final CustomerRepository repo;


public CustomerService(CustomerRepository repo) { this.repo = repo; }


public Customer create(Customer c) { return repo.save(c); }
public Customer get(Long id) { return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Customer", id)); }
public List<Customer> list() { return repo.findAll(); }
public Customer update(Long id, Customer updated) {
Customer c = get(id);
c.setName(updated.getName()); c.setEmail(updated.getEmail()); c.setAddress(updated.getAddress()); c.setPhone(updated.getPhone());
return repo.save(c);
}
public void delete(Long id) { repo.delete(get(id)); }
}