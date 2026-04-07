package com.coforge.services;

import java.util.List;
import java.util.Locale;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coforge.dtos.RestaurantViewDto;
import com.coforge.entities.Customer;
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
        restaurant.setAuthorizationStatus("PENDING");
        return restaurantRepository.save(restaurant);
    }

    public Restaurants updateRestaurant(Restaurants restaurant) {
        Restaurants existingRestaurant = restaurantRepository.findById(restaurant.getRestaurantId())
                .orElseThrow(() -> new RuntimeException("Restaurant not found with id: " + restaurant.getRestaurantId()));
        restaurant.setAuthorizationStatus(existingRestaurant.getAuthorizationStatus());
        return restaurantRepository.save(restaurant);
    }

    public void deleteRestaurant(Long id) {
        if (!restaurantRepository.existsById(id)) {
            throw new RuntimeException("Restaurant not found with id: " + id);
        }
        restaurantRepository.deleteById(id);
    }

    public RestaurantViewDto viewRestaurant(Long id) {
        Restaurants restaurant = restaurantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Restaurant not found with id: " + id));
        return mapToViewDto(restaurant);
    }

    public List<RestaurantViewDto> viewAllRestaurants() {
        List<Restaurants> restaurants = restaurantRepository.findAll();
        return restaurants.stream()
                .map(this::mapToViewDto)
                .toList();
    }

    public Restaurants approveRestaurant(Long restaurantId) {
        return updateAuthorizationStatus(restaurantId, "APPROVED");
    }

    public Restaurants rejectRestaurant(Long restaurantId) {
        return updateAuthorizationStatus(restaurantId, "REJECTED");
    }

    public Restaurants updateAuthorizationStatus(Long restaurantId, String status) {
        Restaurants restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new RuntimeException("Restaurant not found with id: " + restaurantId));

        restaurant.setAuthorizationStatus(normalizeAuthorizationStatus(status));
        return restaurantRepository.save(restaurant);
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
        return itemRepository.findByRestaurantRestaurantId(restaurantId);
    }

    public List<Item> viewItemsByName(String itemName) {
        return itemRepository.findByItemNameContainingIgnoreCase(itemName);
    }

    public List<RestaurantViewDto> getRestaurantByCity(String city) {
        List<Restaurants> restaurants = restaurantRepository.findByAddressCity(city);
        return restaurants.stream()
                .map(this::mapToViewDto)
                .toList();
    }

    public RestaurantViewDto getRestaurantByEmail(String email) {
        Restaurants restaurant = restaurantRepository.findByRestaurantEmail(email);
        if (restaurant == null) {
            throw new RuntimeException("Restaurant not found with email: " + email);
        }
        return mapToViewDto(restaurant);
    }

    private RestaurantViewDto mapToViewDto(Restaurants restaurant) {
        return new RestaurantViewDto(
                restaurant.getRestaurantId(),
                restaurant.getRestaurantName(),
                restaurant.getManagerName(),
                restaurant.getContactNumber(),
                restaurant.getAuthorizationStatus(),
                restaurant.getAddress());
    }

    private String normalizeAuthorizationStatus(String status) {
        if (status == null || status.isBlank()) {
            throw new IllegalArgumentException("Authorization status is required.");
        }

        String normalized = status.trim().toUpperCase(Locale.ROOT);
        if (!List.of("APPROVED", "REJECTED").contains(normalized)) {
            throw new IllegalArgumentException("Authorization status must be APPROVED or REJECTED.");
        }

        return normalized;
    }
    public Restaurants updateRestaurantPasswordByEmail(String email, String newPwd) {
		// TODO Auto-generated method stub
		Restaurants r=restaurantRepository.findByRestaurantEmail(email);
		if(r==null) {
			throw new RuntimeException("Restaurant not found");
		}
		r.setPassword(newPwd);
		restaurantRepository.save(r);
		return r;
	}
}