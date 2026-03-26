package com.coforge.dao;

import java.util.List;

import com.coforge.entities.Restaurants;

public interface RestaurantInterface {


	    Restaurants addRestaurant(Restaurants restaurant);

	    Restaurants updateRestaurant(Restaurants restaurant);

	    void deleteRestaurant(Long id);

	    Restaurants viewRestaurant(Long id);

	    List<Restaurants> viewAllRestaurants();
	}
