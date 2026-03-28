package com.coforge.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.coforge.entities.Restaurants;
import com.coforge.services.RestaurantService;

@RestController
@RequestMapping("/restaurant")
public class RestaurantController {

    @Autowired
    private RestaurantService restaurantService;

    @PostMapping("/add")
    public Restaurants addRestaurant(@RequestBody Restaurants restaurant) {
        return restaurantService.addRestaurant(restaurant);
    }

    @PutMapping("/update")
    public Restaurants updateRestaurant(@RequestBody Restaurants restaurant) {
        return restaurantService.updateRestaurant(restaurant);
    }

    @DeleteMapping("/delete/{restaurantId}")
    public String deleteRestaurant(@PathVariable("restaurantId") Long id) {
        restaurantService.deleteRestaurant(id);
        return "Restaurant deleted with ID: " + id;
    }

    @GetMapping("/view/{restaurantId}")
    public Restaurants viewRestaurant(@PathVariable("restaurantId") Long id) {
        return restaurantService.viewRestaurant(id);
    }

    @GetMapping("/viewall")
    public List<Restaurants> viewAllRestaurants() {
        return restaurantService.viewAllRestaurants();
    }
}