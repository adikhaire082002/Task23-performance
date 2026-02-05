package com.example.performance.repository;

import com.example.performance.dto.CustomerNameOnly;
import com.example.performance.entity.Customer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    @Query(
            value = "select c.id as id, c.name as name from Customer c",
            countQuery = "select count(c.id) from Customer c"
    )
    Page<CustomerNameOnly> findCustomerPage(Pageable pageable);


    @Query("""
            select distinct c
            from Customer c
            left join fetch c.addresses
            """)
    List<Customer> findAllWithAddresses();
//    @EntityGraph(attributePaths = "addresses")
//    List<Customer> findAll();
}