package com.coforge.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coforge.entities.Item;
import com.coforge.entities.Restaurants;
import com.coforge.repository.ItemRepository;
import com.coforge.repository.RestaurantRepo;

@Service
public class RestaurantService {

    @Autowired
    private RestaurantRepo restaurantRepository;

    @Autowired
    private ItemRepository itemRepository;

    public Restaurants addRestaurant(Restaurants restaurant) {
        return restaurantRepository.save(restaurant);
    }

    public Restaurants updateRestaurant(Restaurants restaurant) {
        if (!restaurantRepository.existsById(restaurant.getRestaurantId())) {
            throw new RuntimeException("Restaurant not found with id: " + restaurant.getRestaurantId());
        }
        return restaurantRepository.save(restaurant);
    }

    public void deleteRestaurant(Long id) {
        if (!restaurantRepository.existsById(id)) {
            throw new RuntimeException("Restaurant not found with id: " + id);
        }
        restaurantRepository.deleteById(id);
    }

    public Restaurants viewRestaurant(Long id) {
        return restaurantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Restaurant not found with id: " + id));
    }

    public List<Restaurants> viewAllRestaurants() {
        return restaurantRepository.findAll();
    }

    public Item addItemToRestaurant(Long restaurantId, Item item) {
        Restaurants restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new RuntimeException("Restaurant not found with id: " + restaurantId));

        item.setRestaurant(restaurant);
        item = itemRepository.save(item);
        return item;
    }

    public List<Item> getRestaurantItems(Long restaurantId) {
        Restaurants restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new RuntimeException("Restaurant not found with id: " + restaurantId));

        return restaurant.getItemList();
    }

    public List<Item> viewItemsByCategory(String category) {
        return itemRepository.findByCategoryIgnoreCase(category);
    }

    public List<Item> viewItemsByRestaurant(Long restaurantId) {
        // existing route via Restaurants, but now direct query by restaurant id
        return itemRepository.findByRestaurantRestaurantId(restaurantId);
    }

    public List<Item> viewItemsByName(String itemName) {
        return itemRepository.findByItemNameContainingIgnoreCase(itemName);
    }
    
    public List<Restaurants> getRestaurantByCity(String city) {
        return restaurantRepository.findByAddressCity(city);
    }
}