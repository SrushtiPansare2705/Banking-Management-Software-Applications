package com.bankingsystem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bankingsystem.entity.Customer;
import com.bankingsystem.repository.CustomerRepository;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    public List<Customer> getAllCustomer()
    {
        return customerRepository.findAll();
    }

    public Optional<Customer> CustomerById(Long id)
    {
        return customerRepository.findById(id);
    }

    public Customer saveCustomer(Customer customer)
    {
        return customerRepository.save(customer);
    }

    public void deleteCustomerData(Long id)
    {
        customerRepository.deleteById(id);
    }
}