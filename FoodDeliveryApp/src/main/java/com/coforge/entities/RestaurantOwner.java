package com.coforge.entities;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class RestaurantOwner {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long restrauntId;
	private String restrauntName;
	private String restrauntEmail;
	private String password;
	private String location;
}
