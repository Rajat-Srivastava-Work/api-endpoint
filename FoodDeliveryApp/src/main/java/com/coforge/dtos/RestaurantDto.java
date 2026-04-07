package com.coforge.dtos;

import com.coforge.entities.Address;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class RestaurantDto {
	
	private long restaurantId;
	
	@NotBlank(message = "Restaurant name cannot be blank")
	private String restaurantName;
	
	@NotBlank(message = "Manager name cannot be blank")
	private String managerName;
	
	@NotBlank(message = "Contact number cannot be blank")
	@Pattern(
			regexp = "^[6-9][0-9]{9}$",
			message = "Contact number must start with 6, 7, 8, or 9 and contain exactly 10 digits"
			)
 
	private String contactNumber;
	
	private Address address;
	
	@NotBlank(message = "Email cannot be blank")
	@Email(message = "Email should be valid")
	private String restaurantEmail;
	
	@NotBlank(message = "Password cannot be blank")
	@Pattern(
		       regexp = "^(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&]).+$",
		       message = "Password must contain at least 1 uppercase letter, 1 digit, and 1 special character"
    )
	private String password;
	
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
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		this.address = address;
	}
	public String getRestaurantEmail() {
		
		return restaurantEmail;
	}
	public void setRestaurantEmail(String restaurantEmail) {
		this.restaurantEmail = restaurantEmail;
	}
}
