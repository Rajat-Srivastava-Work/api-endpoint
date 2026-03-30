package com.coforge.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coforge.entities.Item;
import com.coforge.entities.Restaurants;
import com.coforge.repository.ItemRepository;
import com.coforge.repository.RestaurantRepo;

@Service
public class ItemService {

    @Autowired
    private ItemRepository itemRepository;

    @Autowired
    private RestaurantRepo restaurantRepository;

    public List<Item> getAllItems() {
        return itemRepository.findAll();
    }

    public Item getItemById(Integer itemId) {
        return itemRepository.findById(itemId)
                .orElseThrow(() -> new RuntimeException("Item not found with id: " + itemId));
    }

    
    public Item addItem(Item item) {
        return itemRepository.save(item);
    }

    public Item addItemToRestaurant(Long restaurantId, Item item) {
        Restaurants restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new RuntimeException("Restaurant not found with id: " + restaurantId));
        item.setRestaurant(restaurant);
        return itemRepository.save(item);
    }

    public Item updateItem(Integer itemId, Item item) {
        Item existing = getItemById(itemId);
        existing.setItemName(item.getItemName());
        existing.setCategory(item.getCategory());
        existing.setQuantity(item.getQuantity());
        existing.setCost(item.getCost());

        if (item.getRestaurant() != null) {
            Restaurants restaurant = restaurantRepository.findById(item.getRestaurant().getRestaurantId())
                    .orElseThrow(() -> new RuntimeException("Restaurant not found with id: " + item.getRestaurant().getRestaurantId()));
            existing.setRestaurant(restaurant);
        }

        return itemRepository.save(existing);
    }

    public void deleteItem(Integer itemId) {
        if (!itemRepository.existsById(itemId)) {
            throw new RuntimeException("Item not found with id: " + itemId);
        }
        itemRepository.deleteById(itemId);
    }

    public List<Item> getItemsByCategory(String category) {
        return itemRepository.findByCategoryIgnoreCase(category);
    }

    public List<Item> getItemsByRestaurant(Long restaurantId) {
        return itemRepository.findByRestaurantRestaurantId(restaurantId);
    }

    public List<Item> searchItemsByName(String itemName) {
        return itemRepository.findByItemNameContainingIgnoreCase(itemName);
    }
}