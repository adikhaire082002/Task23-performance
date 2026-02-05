package com.example.performance.controller;

import com.example.performance.dto.CustomerNameOnly;
import com.example.performance.entity.Customer;
import com.example.performance.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class CustomerController {

    @Autowired
    private  CustomerRepository customerRepository;

    @GetMapping("/customers")
    public List<Customer> getCustomers() {

//        List<Customer> customers = customerRepository.findAll();
//
//        customers.forEach(c -> {
//
//            System.out.println(c.getAddresses().size());  // THIS line triggers N+1
//        });

        List<Customer> customers = customerRepository.findAllWithAddresses();

        return customers;
    }

    @GetMapping("/customers/page")
    public Page<CustomerNameOnly> getCustomersPage(Pageable pageable) {
        return customerRepository.findCustomerPage(pageable);
    }
}