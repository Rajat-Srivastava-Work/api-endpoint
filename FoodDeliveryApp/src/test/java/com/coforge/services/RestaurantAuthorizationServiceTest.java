package com.coforge.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.coforge.entities.Restaurants;
import com.coforge.repository.CustomerRepository;
import com.coforge.repository.ItemRepository;
import com.coforge.repository.RestaurantRepo;
import com.coforge.security.JwtUtil;

@ExtendWith(MockitoExtension.class)
class RestaurantAuthorizationServiceTest {

    @Mock
    private RestaurantRepo restaurantRepository;

    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private JwtUtil jwtUtil;

    @Mock
    private ItemRepository itemRepository;

    @InjectMocks
    private AuthService authService;

    @InjectMocks
    private RestaurantService restaurantService;

    @Test
    void registerRestaurantShouldDefaultAuthorizationStatusToPending() {
        Restaurants restaurant = new Restaurants();
        restaurant.setRestaurantEmail("demo@restaurant.com");

        when(restaurantRepository.findByRestaurantEmail("demo@restaurant.com")).thenReturn(null);
        when(restaurantRepository.save(any(Restaurants.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Restaurants savedRestaurant = authService.registerRestaurant(restaurant);

        assertEquals("PENDING", savedRestaurant.getAuthorizationStatus());
        verify(restaurantRepository).save(restaurant);
    }

    @Test
    void approveRestaurantShouldUpdateAuthorizationStatus() {
        Restaurants restaurant = new Restaurants();
        restaurant.setRestaurantId(10L);
        restaurant.setAuthorizationStatus("PENDING");

        when(restaurantRepository.findById(10L)).thenReturn(Optional.of(restaurant));
        when(restaurantRepository.save(any(Restaurants.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Restaurants approvedRestaurant = restaurantService.updateAuthorizationStatus(10L, "APPROVED");

        assertEquals("APPROVED", approvedRestaurant.getAuthorizationStatus());
        verify(restaurantRepository).save(restaurant);
    }

    @Test
    void rejectRestaurantShouldUpdateAuthorizationStatus() {
        Restaurants restaurant = new Restaurants();
        restaurant.setRestaurantId(11L);
        restaurant.setAuthorizationStatus("PENDING");

        when(restaurantRepository.findById(11L)).thenReturn(Optional.of(restaurant));
        when(restaurantRepository.save(any(Restaurants.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Restaurants rejectedRestaurant = restaurantService.updateAuthorizationStatus(11L, "REJECTED");

        assertEquals("REJECTED", rejectedRestaurant.getAuthorizationStatus());
        verify(restaurantRepository).save(restaurant);
    }
}
