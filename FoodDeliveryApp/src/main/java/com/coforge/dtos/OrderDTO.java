package com.coforge.dtos;

import java.util.List;

public class OrderDTO {
	private Long customerId;
	private List<Long> foodIds;
	public Long getCustomerId() {
		return customerId;
	}
	public void setCustomerId(Long customerId) {
		this.customerId = customerId;
	}
	public List<Long> getFoodIds() {
		return foodIds;
	}
	public void setFoodIds(List<Long> foodIds) {
		this.foodIds = foodIds;
	}
	

}
