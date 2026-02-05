package com.example.performance.controller;

import com.example.performance.entity.Customer;
import com.example.performance.entity.User;
import com.example.performance.repository.CustomerRepository;
import com.example.performance.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CustomerRepository customerRepository;
//
//    @GetMapping("/users")
//    public List<User> getUsers() {
//
//        List<User> users = userRepository.findAll();
//
//        users.forEach(user -> {
//
//            System.out.println(user.getOrders().size());  // This line triggers LAZY loading
//        });
//
//        return users;
//    }

    @GetMapping("/users")
    public List<User> getUsers() {
        return userRepository.findAllWithOrders();
    }


}