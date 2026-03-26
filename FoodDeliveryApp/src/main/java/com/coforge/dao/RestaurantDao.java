	package com.coforge.dao;
	 
	import java.util.List;
	import java.util.Optional;
	 
	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.stereotype.Repository;

import com.coforge.entities.Restaurants;
import com.coforge.repository.RestaurantRepo;
	 
	@Repository
	public class RestaurantDao implements RestaurantInterface{
	 
	    @Autowired
	    private RestaurantRepo restaurantRepo;

	    public Restaurants addRestaurant(Restaurants restaurant) {
	        return restaurantRepo.save(restaurant);
	    }

	    public Restaurants updateRestaurant(Restaurants restaurant) {
	        return restaurantRepo.save(restaurant);
	    }

	    public void deleteRestaurant(Long id) {
	        restaurantRepo.deleteById(id);
	    }

	    public Restaurants viewRestaurant(Long id) {
	        Optional<Restaurants> opt = restaurantRepo.findById(id);
	        return opt.orElse(null);  
	    }

	    public List<Restaurants> viewAllRestaurants() {
	        return restaurantRepo.findAll();
	    }
	}