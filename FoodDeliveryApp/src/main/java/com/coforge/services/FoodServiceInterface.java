package com.coforge.services;

import java.util.List;

import com.coforge.dtos.AddFoodDTO;
import com.coforge.entities.Food;

public interface FoodServiceInterface {
	Food addFood(AddFoodDTO foodDto);
	List<Food> getAllFoods();
	Food getFoodById(long id);
	Food updateFood(long id,Food food);
	void deleteFood(long id);

}
