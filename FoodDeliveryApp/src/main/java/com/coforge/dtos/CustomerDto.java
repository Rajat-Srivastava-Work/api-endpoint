package com.coforge.dtos;

import com.coforge.entities.Caddress;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public class CustomerDto {

	@NotBlank(message = "First name cannot be blank")
	private String firstName;
	
	@NotBlank(message = "Last name cannot be blank")
	private String lastName;
	
	@NotNull(message = "Age cannot be null")
	@Min(value = 18, message = "Age must be at least 18")
	private int age;
	
	@NotBlank(message = "Mobile number cannot be blank")
	@Pattern(
			regexp = "^[6-9][0-9]{9}$",
			message = "Phone number must start with 6, 7, 8, or 9 and contain exactly 10 digits"
			)
	private String mobileNumber;
	
	private Caddress address;
	
	@NotBlank(message = "Email cannot be blank")
	@Email(message = "Email should be valid")
	private String email;
	
	@NotBlank(message = "Password cannot be blank")
	@Pattern(
		       regexp = "^(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&]).+$",
		       message = "Password must contain at least 1 uppercase letter, 1 digit, and 1 special character"
    )
	private String password;
	
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getMobileNumber() {
		return mobileNumber;
	}
	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}
	public Caddress getAddress() {
		return address;
	}
	public void setAddress(Caddress address) {
		this.address = address;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
}