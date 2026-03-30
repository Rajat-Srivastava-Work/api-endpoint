package com.coforge.dtos;
 
import com.coforge.entities.Address;

import com.coforge.entities.Restaurants;
 
import lombok.AllArgsConstructor;

import lombok.Data;

import lombok.NoArgsConstructor;
 
@AllArgsConstructor

@NoArgsConstructor

@Data

public class ViewRestaurantDto {
 
    private Long restaurantId;

    private String restaurantName;

    private Address address;
 
    public ViewRestaurantDto(Restaurants r) {

        this.restaurantId = r.getRestaurantId();

        this.restaurantName = r.getRestaurantName();

        this.address = r.getAddress();
 
    }
 
	public ViewRestaurantDto(String restaurantName, Address address, String city, String pincode) {

		super();

		this.restaurantName = restaurantName;

		this.address = address;

	}

}
 