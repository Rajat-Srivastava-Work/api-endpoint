package com.coforge.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.coforge.entities.Food;

public interface FoodRepository extends JpaRepository<Food, Long> {

}
