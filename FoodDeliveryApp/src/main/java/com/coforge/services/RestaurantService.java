package com.coforge.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coforge.dao.RestaurantDao;
import com.coforge.entities.Restaurants;

@Service
public class RestaurantService {

    @Autowired
    private RestaurantDao restaurantDao;

    public Restaurants addRestaurant(Restaurants restaurant) {
        return restaurantDao.addRestaurant(restaurant);
    }

    public Restaurants updateRestaurant(Restaurants restaurant) {
        return restaurantDao.updateRestaurant(restaurant);
    }

    public void deleteRestaurant(Long id) {
        restaurantDao.deleteRestaurant(id);
    }

    public Restaurants viewRestaurant(Long id) {
        return restaurantDao.viewRestaurant(id);
    }

    public List<Restaurants> viewAllRestaurants() {
        return restaurantDao.viewAllRestaurants();
    }
}
