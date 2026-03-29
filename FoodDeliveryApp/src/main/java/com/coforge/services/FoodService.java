package com.coforge.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coforge.dtos.AddFoodDTO;
import com.coforge.entities.Food;
import com.coforge.entities.Item;
import com.coforge.repository.FoodRepository;
import com.coforge.repository.ItemRepository;

@Service
public class FoodService implements FoodServiceInterface {
	
	@Autowired
	private FoodRepository foodRepo;

	@Autowired
	private ItemRepository itemRepo;

	@Override
	public Food addFood(AddFoodDTO foodDto) {
		// Fetch the item to get the cost/price
		Item item = itemRepo.findById(foodDto.getItemId())
				.orElseThrow(() -> new RuntimeException("Item not found with id: " + foodDto.getItemId()));

		// Create food with price from item's cost
		Food food = new Food(foodDto.getFoodName(), item.getCost(), foodDto.getRestaurantId());
		return foodRepo.save(food);
	}

	@Override
	public List<Food> getAllFoods() {
		return foodRepo.findAll();
	}

	@Override
	public Food getFoodById(long id) {
		return foodRepo.findById(id)
				.orElseThrow(() -> new RuntimeException("Food not found with id: " + id));
	}

	@Override
	public Food updateFood(long id, Food food) {
		Food existing = getFoodById(id);
		existing.setFoodName(food.getFoodName());
		existing.setPrice(food.getPrice());
		existing.setRestaurantId(food.getRestaurantId());
		return foodRepo.save(existing);
	}

	@Override
	public void deleteFood(long id) {
		if (!foodRepo.existsById(id)) {
			throw new RuntimeException("Food not found with id: " + id);
		}
		foodRepo.deleteById(id);
	}
}
