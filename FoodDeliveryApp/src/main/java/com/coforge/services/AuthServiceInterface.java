package com.coforge.services;

import com.coforge.dtos.AuthResponse;
import com.coforge.dtos.CustomerDto;
import com.coforge.dtos.RestaurantDto;
import com.coforge.entities.Customer;
import com.coforge.entities.Restaurants;

public interface AuthServiceInterface {
	Customer registerCustomer(CustomerDto dto);
	Restaurants registerRestaurant(RestaurantDto dto);
	AuthResponse loginCustomer(CustomerDto dto);
	AuthResponse loginRestaurant(RestaurantDto dto);
}