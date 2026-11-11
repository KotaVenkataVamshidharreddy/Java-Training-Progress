package com.codewithme.www.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.codewithme.www.model.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer,Integer> {

}
