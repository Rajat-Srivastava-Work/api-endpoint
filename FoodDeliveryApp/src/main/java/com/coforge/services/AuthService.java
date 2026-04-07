package com.coforge.services;

import com.coforge.dtos.LoginDTO;
import com.coforge.dtos.RestaurantLoginDTO;
import com.coforge.entities.Customer;
import com.coforge.entities.Restaurants;
import com.coforge.repository.CustomerRepository;
import com.coforge.repository.RestaurantRepo;
import com.coforge.security.JwtUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private RestaurantRepo restaurantRepository;

    @Autowired
    private JwtUtil jwtUtil;

    public String loginCustomer(LoginDTO loginDto) {
        Customer customer = customerRepository.findByEmail(loginDto.getEmail());
        if (customer == null) {
            throw new RuntimeException("Customer not found with email: " + loginDto.getEmail());
        }

        if (!customer.getPassword().equals(loginDto.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }

        return jwtUtil.generateToken(customer.getEmail(), "CUSTOMER");
    }

    public void registerCustomer(Customer customer) {
        if (customerRepository.findByEmail(customer.getEmail()) != null) {
            throw new RuntimeException("Customer already exists with this email");
        }
        customerRepository.save(customer);
    }

    public String loginRestaurant(RestaurantLoginDTO loginDto) {
        Restaurants restaurant = restaurantRepository.findByRestaurantEmail(loginDto.getRestaurantEmail());
        if (restaurant == null) {
            throw new RuntimeException("Restaurant not found with email: " + loginDto.getRestaurantEmail());
        }

        if (!restaurant.getPassword().equals(loginDto.getPassword())) {
            throw new RuntimeException("Invalid restaurant email or password");
        }

        return jwtUtil.generateToken(restaurant.getRestaurantEmail(), "RESTAURANT");
    }

    public String loginAdmin(LoginDTO loginDto) {
        if (!"admin".equals(loginDto.getEmail()) || !"admin123".equals(loginDto.getPassword())) {
            throw new RuntimeException("Invalid admin credentials");
        }
        return jwtUtil.generateToken(loginDto.getEmail(), "ADMIN");
    }

    public Restaurants registerRestaurant(Restaurants restaurant) {
        if (restaurantRepository.findByRestaurantEmail(restaurant.getRestaurantEmail()) != null) {
            throw new RuntimeException("Restaurant already exists with this email");
        }
        restaurant.setAuthorizationStatus("PENDING");
        return restaurantRepository.save(restaurant);
    }
    
	public String updateCustomerPasswordByEmail(String email, String newPwd) {
		// TODO Auto-generated method stub
		Customer c=customerRepository.findByEmail(email);
		if(c==null) {
			throw new RuntimeException("Customer not found");
		}
		c.setPassword(newPwd);
		customerRepository.save(c);
		return jwtUtil.generateToken(c.getEmail(), "CUSTOMER");
	}
	
	public String updateRestaurantPasswordByEmail(String email, String newPwd) {
		// TODO Auto-generated method stub
		Restaurants r=restaurantRepository.findByRestaurantEmail(email);
		if(r==null) {
			throw new RuntimeException("Restaurant not found");
		}
		r.setPassword(newPwd);
		restaurantRepository.save(r);
		return jwtUtil.generateToken(r.getRestaurantEmail(), "RESTAURANT");
	}
}