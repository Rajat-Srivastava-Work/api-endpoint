package com.coforge.services;

import java.util.List;

import com.coforge.entities.Customer;
import com.coforge.entities.Restaurants;

public interface RestaurantServiceInterface {

    Restaurants addRestaurant(Restaurants restaurant);

    Restaurants updateRestaurant(Restaurants restaurant);

    void deleteRestaurant(Long restaurantId);

    Restaurants getRestaurantById(Long restaurantId);

    List<Restaurants> getAllRestaurants();

    Restaurants updateAuthorizationStatus(Long restaurantId, String status);
    

}