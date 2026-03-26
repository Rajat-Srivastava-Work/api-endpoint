package com.coforge.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.coforge.entities.Restaurants;

public interface RestaurantRepo extends JpaRepository<Restaurants, Long>
{
//	public Restaurants findByContactNumber(String contactNumber);
//	
//    @Query("select r from Restaurants r")
//	public List<Restaurants> getRestByLocation();
//
//	public Restaurants findByRestaurantName(String restaurantName);
//
//	@Query("select r from Restaurants r where r.restaurantName=?")
//	public Restaurants getResByName(String restaurantName);
	
	
}