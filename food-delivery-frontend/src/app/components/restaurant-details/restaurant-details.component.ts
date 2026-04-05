import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { RestaurantService } from '../../services/restaurant.service';
import { RestaurantSessionService } from '../../services/restaurant-session.service';
import { RestaurantViewDto } from '../../models/restaurant.model';

@Component({
  selector: 'app-restaurant-details',
  imports: [CommonModule, RouterLink],
  templateUrl: './restaurant-details.component.html',
  styleUrls: ['./restaurant-details.component.css']
})
export class RestaurantDetailsComponent implements OnInit {
  restaurant: RestaurantViewDto | null = null;
  restaurantId: number | null = null;
  isLoading: boolean = true;
  errorMessage: string = '';

  constructor(
    private restaurantService: RestaurantService,
    private sessionService: RestaurantSessionService
  ) {}

  ngOnInit() {
    this.loadRestaurantContext();
  }

  loadRestaurantContext() {
    const storedId = this.sessionService.getRestaurantId();
    if (storedId) {
      // Verify the stored restaurant still exists
      this.restaurantService.getRestaurantById(storedId).subscribe({
        next: (restaurant) => {
          this.restaurantId = restaurant.restaurantId;
          this.loadRestaurantDetails();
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
      this.errorMessage = 'Please log in to view restaurant details.';
      this.isLoading = false;
      return;
    }

    this.restaurantService.getRestaurantByEmail(restaurantEmail).subscribe({
      next: (restaurant) => {
        this.restaurantId = restaurant.restaurantId;
        this.sessionService.setRestaurantId(restaurant.restaurantId);
        this.loadRestaurantDetails();
      },
      error: (error) => {
        this.errorMessage = 'Unable to resolve restaurant context. Please log in again.';
        console.error('Error resolving restaurant context:', error);
        this.isLoading = false;
        // Clear session and redirect to login
        this.sessionService.clear();
        setTimeout(() => {
          // Could redirect but since this is details, just show error
        }, 2000);
      }
    });
  }

  loadRestaurantDetails() {
    if (!this.restaurantId) {
      this.errorMessage = 'Restaurant context not available.';
      this.isLoading = false;
      return;
    }

    this.restaurantService.getRestaurantById(this.restaurantId).subscribe({
      next: (response) => {
        this.restaurant = response;
        this.isLoading = false;
      },
      error: (error) => {
        this.errorMessage = 'Failed to load restaurant details. Please try again.';
        this.isLoading = false;
        console.error('Error loading details:', error);
      }
    });
  }

  getStatusBadgeClass(status: string): string {
    switch (status) {
      case 'APPROVED':
        return 'bg-success';
      case 'REJECTED':
        return 'bg-danger';
      case 'PENDING':
        return 'bg-warning';
      default:
        return 'bg-secondary';
    }
  }
}
