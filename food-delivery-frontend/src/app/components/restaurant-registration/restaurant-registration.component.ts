import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { RestaurantService } from '../../services/restaurant.service';
import { Restaurant } from '../../models/restaurant.model';

@Component({
  selector: 'app-restaurant-registration',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './restaurant-registration.component.html',
  styleUrls: ['./restaurant-registration.component.css']
})
export class RestaurantRegistrationComponent {
  restaurant: Restaurant = {
    restaurantId: 0,
    restaurantName: '',
    managerName: '',
    contactNumber: '',
    restaurantEmail: '',
    password: '',
    authorizationStatus: 'PENDING',
    address: {
      area: '',
      city: '',
      state: '',
      country: '',
      pincode: ''
    }
  };

  constructor(private restaurantService: RestaurantService, private router: Router) {}

  onSubmit(): void {
    this.restaurantService.createRestaurant(this.restaurant).subscribe({
      next: () => {
        alert('Restaurant registered successfully! Please login to continue.');
        this.router.navigate(['/restaurant/login']);
      },
      error: (error) => {
        console.error('Registration error:', error);
        alert('Unable to register restaurant. Please try again.');
      }
    });
  }
}
