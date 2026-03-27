package com.coforge.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class Food {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long foodId;
	private String foodName;
	private double price;
	private long restaurantId;
	
	public Food(String foodName, double price, long restaurantId) {
		super();
		this.foodName = foodName;
		this.price = price;
		this.restaurantId = restaurantId;
	}
	
	
}
