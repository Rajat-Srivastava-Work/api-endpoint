package com.coforge.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class AddFoodDTO {

    @NotBlank(message = "Food name cannot be blank")
    private String foodName;

    @NotNull(message = "Restaurant ID cannot be null")
    private long restaurantId;

    @NotNull(message = "Item ID cannot be null")
    private Integer itemId;

    public AddFoodDTO() {}

    public AddFoodDTO(String foodName, long restaurantId, Integer itemId) {
        this.foodName = foodName;
        this.restaurantId = restaurantId;
        this.itemId = itemId;
    }

    public String getFoodName() {
        return foodName;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public long getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(long restaurantId) {
        this.restaurantId = restaurantId;
    }

    public Integer getItemId() {
        return itemId;
    }

    public void setItemId(Integer itemId) {
        this.itemId = itemId;
    }
}