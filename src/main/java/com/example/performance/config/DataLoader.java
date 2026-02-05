package com.example.performance.config;

import com.example.performance.entity.Address;
import com.example.performance.entity.Customer;
import com.example.performance.entity.Order;
import com.example.performance.entity.User;
import com.example.performance.repository.AddressRepository;
import com.example.performance.repository.CustomerRepository;
import com.example.performance.repository.OrderRepository;
import com.example.performance.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {
//
//    @Bean
//    CommandLineRunner loadData(UserRepository userRepo, OrderRepository orderRepo) {
//        return args -> {
//            User user = new User();
//            user.setName("Aditya");
//            userRepo.save(user);
//
//            for (int i = 1; i <= 3; i++) {
//                Order order = new Order();
//                order.setProduct("Product " + i);
//                order.setPrice(100 * i);
//                order.setUser(user);
//                orderRepo.save(order);
//            }
//        };
//    }

    @Bean
    CommandLineRunner loadData(CustomerRepository customerRepo, AddressRepository addressRepo) {
        return args -> {
            Customer customer1 = new Customer();
            customer1.setName("Customer A");
            customerRepo.save(customer1);

            for (int i = 1; i <= 3; i++) {
                Address address = new Address();
                address.setCity("City " + i);
                address.setCustomer(customer1);
                addressRepo.save(address);
            }

        };
    }


}