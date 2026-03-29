package com.coforge.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.coforge.entities.Item;

public interface ItemRepository extends JpaRepository<Item, Integer> {

    List<Item> findByCategoryIgnoreCase(String category);

    List<Item> findByRestaurantRestaurantId(Long restaurantId);

    List<Item> findByItemNameContainingIgnoreCase(String itemName);

}