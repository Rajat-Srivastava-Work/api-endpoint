package com.coforge.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.coforge.entities.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long>{

	Customer findByEmail(String email);

}
