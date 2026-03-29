package com.coforge.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.coforge.dtos.AddFoodDTO;
import com.coforge.entities.Food;
import com.coforge.services.FoodService;

@RestController
@RequestMapping("/api/foods")
@CrossOrigin
public class FoodController {
	
	@Autowired
	private FoodService service;
	
	@PostMapping
	public Food addFood(@RequestBody AddFoodDTO foodDto) {
		return service.addFood(foodDto);
	}
	
	@GetMapping
	public List<Food> getAllFoods(){
		return service.getAllFoods();
	}
	
	@GetMapping("/{id}")
	public Food getFoodById(@PathVariable long id) {
		return service.getFoodById(id);
	}
	
	@PutMapping("/{id}")
	public Food updateFood(@PathVariable("id") long id,@RequestBody Food food) {
		return service.updateFood(id, food);
	}
	
	@DeleteMapping("/{id}")
	public String deleteFood(@PathVariable long id) {
		service.deleteFood(id);
		return "Food deleted successfully";
	}
}