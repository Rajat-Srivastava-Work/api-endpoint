package com.coforge.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coforge.entities.Food;
import com.coforge.repository.FoodRepository;

@Service
public class FoodService implements FoodServiceInterface {
	
	@Autowired
	private FoodRepository foodRepo;

	@Override
	public Food addFood(Food food) {
		// TODO Auto-generated method stub
		return foodRepo.save(food);
	}

	@Override
	public List<Food> getAllFoods() {
		// TODO Auto-generated method stub
		return foodRepo.findAll();
	}

	@Override
	public Food getFoodById(long id) {
		// TODO Auto-generated method stub
		return foodRepo.findById(id)
				.orElseThrow(()->new RuntimeException("Food not found"));
	}

	@Override
	public Food updateFood(long id, Food food) {
		// TODO Auto-generated method stub
		Food existing=getFoodById(id);
		existing.setFoodName(food.getFoodName());
		existing.setPrice(food.getPrice());
		existing.setRestaurantId(food.getRestaurantId());
		return foodRepo.save(existing);
	}

	@Override
	public void deleteFood(long id) {
		// TODO Auto-generated method stub
		foodRepo.deleteById(id);
	}

}
