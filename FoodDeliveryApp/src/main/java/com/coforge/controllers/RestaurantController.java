package com.coforge.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.coforge.dtos.RestaurantViewDto;
import com.coforge.entities.Item;
import com.coforge.entities.Restaurants;
import com.coforge.services.ItemService;
import com.coforge.services.RestaurantService;

import jakarta.validation.Valid;

@Valid
@RestController
@RequestMapping("/api/restaurants")
@CrossOrigin
public class RestaurantController {

    @Autowired
    private RestaurantService restaurantService;

    @Autowired
    private ItemService itemService;

    @PostMapping
    public Restaurants addRestaurant(@RequestBody Restaurants restaurant) {
        return restaurantService.addRestaurant(restaurant);
    }

    @PutMapping("/update/{id}")
    public Restaurants updateRestaurant(@PathVariable long id, @RequestBody Restaurants restaurant) {
        restaurant.setRestaurantId(id);
        return restaurantService.updateRestaurant(restaurant);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteRestaurant(@PathVariable("id") Long id) {
        restaurantService.deleteRestaurant(id);
        return "Restaurant deleted with ID: " + id;
    }

    @GetMapping("/view/{id}")
    public RestaurantViewDto viewRestaurant(@PathVariable("id") Long id) {
        return restaurantService.viewRestaurant(id);
    }

    @GetMapping
    public List<RestaurantViewDto> viewAllRestaurants() {
        return restaurantService.viewAllRestaurants();
    }

    @PostMapping("/{restaurantId}/items")
    public Item addItemToRestaurant(@PathVariable Long restaurantId, @RequestBody Item item) {
        return itemService.addItemToRestaurant(restaurantId, item);
    }

    @GetMapping("/{restaurantId}/items")
    public List<Item> getRestaurantItems(@PathVariable Long restaurantId) {
        return itemService.getItemsByRestaurant(restaurantId);
    }

    @GetMapping("/items/category/{category}")
    public List<Item> getItemsByCategory(@PathVariable String category) {
        return itemService.getItemsByCategory(category);
    }

    @GetMapping("/items/restaurant/{restaurantId}")
    public List<Item> getItemsByRestaurant(@PathVariable Long restaurantId) {
        return itemService.getItemsByRestaurant(restaurantId);
    }

    @GetMapping("/items/name/{itemName}")
    public List<Item> getItemsByName(@PathVariable String itemName) {
        return itemService.searchItemsByName(itemName);
    }
    @GetMapping("/email/{email}")
    public RestaurantViewDto getRestaurantByEmail(@PathVariable String email) {
        return restaurantService.getRestaurantByEmail(email);
    }
    @GetMapping("/city/{city}")
    public List<RestaurantViewDto> getRestaurantsByCity(@PathVariable String city) {
        return restaurantService.getRestaurantByCity(city);
    }
}
