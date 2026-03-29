package com.coforge.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.coforge.entities.FoodCart;

public interface FoodCartRepository extends JpaRepository<FoodCart, Long> {
   Optional<FoodCart> findByCustomer_Customerid(long customerId);
}