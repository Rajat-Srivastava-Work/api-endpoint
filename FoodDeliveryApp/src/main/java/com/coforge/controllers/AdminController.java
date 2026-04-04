package com.coforge.controllers;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.coforge.dtos.CustomerViewDto;
import com.coforge.dtos.RestaurantViewDto;
import com.coforge.entities.Restaurants;
import com.coforge.services.CustomerService;
import com.coforge.services.RestaurantService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin
public class AdminController {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private RestaurantService restaurantService;

    @DeleteMapping("/customers/{id}")
    public ResponseEntity<String> deleteCustomer(@PathVariable long id, HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        if (!"ADMIN".equals(role)) {
            return ResponseEntity.status(403).body("Access denied");
        }
        customerService.deleteCustomer(id);
        return ResponseEntity.ok("Customer deleted successfully");
    }

    @DeleteMapping("/restaurants/{id}")
    public ResponseEntity<String> deleteRestaurant(@PathVariable long id, HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        if (!"ADMIN".equals(role)) {
            return ResponseEntity.status(403).body("Access denied");
        }
        restaurantService.deleteRestaurant(id);
        return ResponseEntity.ok("Restaurant deleted successfully");
    }

    @PutMapping("/restaurants/{id}/approve")
    public ResponseEntity<?> approveRestaurant(@PathVariable long id, HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        if (!"ADMIN".equals(role)) {
            return ResponseEntity.status(403).body("Access denied");
        }

        Restaurants restaurant = restaurantService.approveRestaurant(id);
        return ResponseEntity.ok(Map.of(
                "message", "Restaurant authorization approved successfully",
                "restaurantId", restaurant.getRestaurantId(),
                "authorizationStatus", restaurant.getAuthorizationStatus()));
    }

    @PutMapping("/restaurants/{id}/reject")
    public ResponseEntity<?> rejectRestaurant(@PathVariable long id, HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        if (!"ADMIN".equals(role)) {
            return ResponseEntity.status(403).body("Access denied");
        }

        Restaurants restaurant = restaurantService.rejectRestaurant(id);
        return ResponseEntity.ok(Map.of(
                "message", "Restaurant authorization rejected successfully",
                "restaurantId", restaurant.getRestaurantId(),
                "authorizationStatus", restaurant.getAuthorizationStatus()));
    }

    @GetMapping("/restaurants")
    public ResponseEntity<?> viewAllRestaurants(HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        if (!"ADMIN".equals(role)) {
            return ResponseEntity.status(403).body("Access denied");
        }
        try {
            List<RestaurantViewDto> restaurants = restaurantService.viewAllRestaurants();
            if (restaurants.isEmpty()) {
                return ResponseEntity.ok().body("No restaurants found");
            }
            return ResponseEntity.ok(restaurants);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error fetching restaurants: " + e.getMessage());
        }
    }

    @GetMapping("/customers")
    public ResponseEntity<?> viewAllCustomers(HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        if (!"ADMIN".equals(role)) {
            return ResponseEntity.status(403).body("Access denied");
        }
        try {
            List<CustomerViewDto> customers = customerService.getAllCustomers();
            if (customers.isEmpty()) {
                return ResponseEntity.ok().body("No customers found");
            }
            return ResponseEntity.ok(customers);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error fetching customers: " + e.getMessage());
        }
    }
}