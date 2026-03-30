package com.coforge.dtos;

import com.coforge.entities.Address;

public class RestaurantViewDto {

    private long restaurantId;

    private String restaurantName;

    private String managerName;

    private String contactNumber;

    private String authorizationStatus;

    private Address address;

    public RestaurantViewDto() {}

    public RestaurantViewDto(long restaurantId, String restaurantName, String managerName, String contactNumber,
            String authorizationStatus, Address address) {
        this.restaurantId = restaurantId;
        this.restaurantName = restaurantName;
        this.managerName = managerName;
        this.contactNumber = contactNumber;
        this.authorizationStatus = authorizationStatus;
        this.address = address;
    }

    public long getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(long restaurantId) {
        this.restaurantId = restaurantId;
    }

    public String getRestaurantName() {
        return restaurantName;
    }

    public void setRestaurantName(String restaurantName) {
        this.restaurantName = restaurantName;
    }

    public String getManagerName() {
        return managerName;
    }

    public void setManagerName(String managerName) {
        this.managerName = managerName;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getAuthorizationStatus() {
        return authorizationStatus;
    }

    public void setAuthorizationStatus(String authorizationStatus) {
        this.authorizationStatus = authorizationStatus;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }
}