package com.coforge.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class FoodDto {
	
	@NotBlank(message = "Food name cannot be blank")
	private String foodName;
	
	@NotNull(message = "Price cannot be null")
	@Positive(message = "Price must be positive")
	private double price;
	
	@NotNull(message = "Restaurant ID cannot be null")
	private long restaurantId;
	
	public FoodDto() {}
	
	public FoodDto(String foodName, double price, long restaurantId) {
		this.foodName = foodName;
		this.price = price;
		this.restaurantId = restaurantId;
	}
	
	public String getFoodName() {
		return foodName;
	}
	
	public void setFoodName(String foodName) {
		this.foodName = foodName;
	}
	
	public double getPrice() {
		return price;
	}
	
	public void setPrice(double price) {
		this.price = price;
	}
	
	public long getRestaurantId() {
		return restaurantId;
	}
	
	public void setRestaurantId(long restaurantId) {
		this.restaurantId = restaurantId;
	}
}
