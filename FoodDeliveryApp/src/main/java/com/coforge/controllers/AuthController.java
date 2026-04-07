package com.coforge.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.coforge.dtos.ForgetPasswordDTO;
import com.coforge.dtos.LoginDTO;
import com.coforge.dtos.RestaurantLoginDTO;
import com.coforge.dtos.SendOtpRequestDto;
import com.coforge.entities.Customer;
import com.coforge.entities.Restaurants;
import com.coforge.repository.CustomerRepository;
import com.coforge.services.AuthService;
import com.coforge.services.CustomerService;
import com.coforge.services.EmailService;

import jakarta.validation.Valid;
import java.util.Map;

@RestController
@RequestMapping("/auth")
@CrossOrigin
public class AuthController {
	
	@Autowired
	private AuthService service;

	
	@Autowired
	private EmailService emailService;

	@Autowired
	private CustomerRepository customerRepository;
	
	@PostMapping("/register/customer")
	public ResponseEntity<Object> registerCustomer(@Valid @RequestBody Customer customer) {
		service.registerCustomer(customer);
		return ResponseEntity.ok(Map.of("message", "Customer registered successfully"));
	}

	@PostMapping("/login/customer")
	public ResponseEntity<Object> loginCustomer(@RequestBody LoginDTO loginDto) {
		String token = service.loginCustomer(loginDto);
		Customer customer = customerRepository.findByEmail(loginDto.getEmail());
		long customerId = customer != null ? customer.getCustomerid() : 0;
		return ResponseEntity.ok(Map.of("token", token, "email", loginDto.getEmail(), "customerId", customerId));
	}
	
	@PostMapping("/forget-password/customer")
	public ResponseEntity<Object> forgetPasswordCustomer(@RequestBody ForgetPasswordDTO forgetPasswordDto) {
		String token = service.updateCustomerPasswordByEmail(forgetPasswordDto.getEmail(),forgetPasswordDto.getNewPassword());
		Customer customer = customerRepository.findByEmail(forgetPasswordDto.getEmail());
		long customerId = customer != null ? customer.getCustomerid() : 0;
		return ResponseEntity.ok(Map.of("token", token, "email", forgetPasswordDto.getEmail(), "customerId", customerId));
	}
	
	

	@PostMapping("/register/restaurant")
	public ResponseEntity<Object> registerRestaurant(@Valid @RequestBody Restaurants restaurant) {
		Restaurants savedRestaurant = service.registerRestaurant(restaurant);
		return ResponseEntity.ok(Map.of(
				"message", "Restaurant registered successfully",
				"restaurantId", savedRestaurant.getRestaurantId(),
				"authorizationStatus", savedRestaurant.getAuthorizationStatus()));
	}

	@PostMapping("/login/restaurant")
	public ResponseEntity<Object> loginRestaurant(@RequestBody RestaurantLoginDTO loginDto) {
		String token = service.loginRestaurant(loginDto);
		return ResponseEntity.ok(Map.of("token", token, "restaurantEmail", loginDto.getRestaurantEmail()));
	}

	@PostMapping("/forget-password/restaurant")
	public ResponseEntity<Object> forgetPasswordRestaurant(@RequestBody ForgetPasswordDTO forgetPasswordDto) {
		String token = service.updateRestaurantPasswordByEmail(forgetPasswordDto.getEmail(),forgetPasswordDto.getNewPassword());
		return ResponseEntity.ok(Map.of("token", token, "restaurantEmail", forgetPasswordDto.getEmail()));
	}

	@PostMapping("/login/admin")
	public ResponseEntity<Object> loginAdmin(@RequestBody LoginDTO loginDto) {
		String token = service.loginAdmin(loginDto);
		return ResponseEntity.ok(Map.of("token", token, "admin", loginDto.getEmail()));
	}
	
	@PostMapping("/customer/send-otp")
	public ResponseEntity<Map<String,String>> login(@RequestBody SendOtpRequestDto otpRequestDto){
		String otp=emailService.sendOtp(otpRequestDto.getEmail());
		return new ResponseEntity<>(Map.of("Message","Otp Sent","otp",otp),HttpStatus.OK);
	}
}