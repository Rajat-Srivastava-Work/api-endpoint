package com.coforge.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.coforge.entities.Restaurants;

public interface RestaurantRepo extends JpaRepository<Restaurants, Long> {

	Restaurants findByRestaurantEmail(String restaurantEmail);

}