package com.coforge.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.coforge.entities.Item;
import com.coforge.services.ItemService;

@RestController
@RequestMapping("/api/items")
@CrossOrigin
public class ItemController {

    @Autowired
    private ItemService itemService;

    @GetMapping
    public List<Item> getAllItems() {
        return itemService.getAllItems();
    }

    @GetMapping("/{id}")
    public Item getItemById(@PathVariable Integer id) {
        return itemService.getItemById(id);
    }


    @PutMapping("/update/{id}")
    public Item updateItem(@PathVariable Integer id, @RequestBody Item item) {
        return itemService.updateItem(id, item);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteItem(@PathVariable Integer id) {
        itemService.deleteItem(id);
        return "Item deleted successfully";
    }

    @GetMapping("/category/{category}")
    public List<Item> getItemsByCategory(@PathVariable String category) {
        return itemService.getItemsByCategory(category);
    }

    @GetMapping("/restaurant/{restaurantId}")
    public List<Item> getItemsByRestaurant(@PathVariable Long restaurantId) {
        return itemService.getItemsByRestaurant(restaurantId);
    }

    @GetMapping("/search/{itemName}")
    public List<Item> searchItemsByName(@PathVariable String itemName) {
        return itemService.searchItemsByName(itemName);
    }
}