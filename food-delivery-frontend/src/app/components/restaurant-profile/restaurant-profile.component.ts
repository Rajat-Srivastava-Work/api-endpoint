import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { RestaurantService } from '../../services/restaurant.service';
import { RestaurantSessionService } from '../../services/restaurant-session.service';
import { Restaurant, RestaurantViewDto } from '../../models/restaurant.model';
import { Address } from '../../models/address.model';

@Component({
  selector: 'app-restaurant-profile',
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './restaurant-profile.component.html',
  styleUrls: ['./restaurant-profile.component.css']
})
export class RestaurantProfileComponent implements OnInit {
  restaurant: Restaurant = {
    restaurantId: 0,
    restaurantName: '',
    managerName: '',
    contactNumber: '',
    restaurantEmail: '',
    password: '',
    authorizationStatus: '',
    address: {
      area: '',
      city: '',
      state: '',
      country: '',
      pincode: ''
    }
  };

  restaurantId: number = 1; // This should come from logged-in restaurant context
  successMessage: string = '';
  errorMessage: string = '';
  isLoading: boolean = false;
  isLoadingProfile: boolean = true;

  constructor(
    private restaurantService: RestaurantService,
    private sessionService: RestaurantSessionService,
    private router: Router
  ) {}

  ngOnInit() {
    this.loadRestaurantProfile();
  }

  loadRestaurantProfile() {
    const storedId = this.sessionService.getRestaurantId();
    if (storedId) {
      // Verify the stored restaurant still exists
      this.restaurantService.getRestaurantById(storedId).subscribe({
        next: (restaurant) => {
          this.restaurantId = restaurant.restaurantId;
          this.loadProfile();
        },
        error: (error) => {
          // Stored restaurant ID is invalid, clear session
          this.sessionService.clear();
          this.loadFromEmail();
        }
      });
      return;
    }

    this.loadFromEmail();
  }

  loadFromEmail() {
    const restaurantEmail = this.sessionService.getRestaurantEmail();
    if (!restaurantEmail) {
      this.errorMessage = 'Please log in to update your profile.';
      return;
    }

    this.restaurantService.getRestaurantByEmail(restaurantEmail).subscribe({
      next: (restaurant) => {
        this.restaurantId = restaurant.restaurantId;
        this.sessionService.setRestaurantId(restaurant.restaurantId);
        this.loadProfile();
      },
      error: (error) => {
        this.errorMessage = 'Unable to resolve restaurant context. Please log in again.';
        console.error('Error resolving restaurant context:', error);
        // Clear session and redirect to login
        this.sessionService.clear();
        setTimeout(() => {
          this.router.navigate(['/restaurant/login']);
        }, 2000);
      }
    });
  }

  loadProfile() {
    this.restaurantService.getRestaurantById(this.restaurantId).subscribe({
      next: (response: RestaurantViewDto) => {
        this.restaurant = {
          ...response,
          restaurantEmail: (response as Restaurant & { restaurantEmail?: string }).restaurantEmail ?? '',
          password: '' // Don't show password
        };
        this.isLoadingProfile = false;
      },
      error: (error) => {
        this.errorMessage = 'Failed to load restaurant profile. Please try again.';
        this.isLoadingProfile = false;
        console.error('Error loading profile:', error);
      }
    });
  }

  onSubmit() {
    if (!this.restaurant.restaurantName || !this.restaurant.managerName ||
        !this.restaurant.contactNumber || !this.restaurant.restaurantEmail) {
      this.errorMessage = 'Please fill in all required fields.';
      return;
    }

    // Validate email format
    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    if (!emailRegex.test(this.restaurant.restaurantEmail)) {
      this.errorMessage = 'Please enter a valid email address.';
      return;
    }

    // Validate phone number (10 digits)
    const phoneRegex = /^\d{10}$/;
    if (!phoneRegex.test(this.restaurant.contactNumber)) {
      this.errorMessage = 'Please enter a valid 10-digit phone number.';
      return;
    }

    this.isLoading = true;
    this.errorMessage = '';
    this.successMessage = '';

    this.restaurantService.updateRestaurant(this.restaurantId, this.restaurant).subscribe({
      next: (response) => {
        this.successMessage = 'Restaurant profile updated successfully!';
        this.isLoading = false;
        // Redirect after 2 seconds
        setTimeout(() => {
          this.router.navigate(['/restaurant/dashboard']);
        }, 2000);
      },
      error: (error) => {
        this.errorMessage = 'Failed to update restaurant profile. Please try again.';
        this.isLoading = false;
        console.error('Error updating profile:', error);
      }
    });
  }
}
