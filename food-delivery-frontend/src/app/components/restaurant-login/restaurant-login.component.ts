import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { RestaurantService } from '../../services/restaurant.service';
import { RestaurantSessionService } from '../../services/restaurant-session.service';

@Component({
  selector: 'app-restaurant-login',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './restaurant-login.component.html',
  styleUrls: ['./restaurant-login.component.css']
})
export class RestaurantLoginComponent {
  loginData = {
    restaurantEmail: '',
    password: ''
  };

  constructor(
    private restaurantService: RestaurantService,
    private sessionService: RestaurantSessionService,
    private router: Router
  ) {}

  onSubmit(): void {
    this.restaurantService.loginRestaurant(this.loginData).subscribe({
      next: (response) => {
        this.sessionService.setRestaurantEmail(this.loginData.restaurantEmail);
        if (response?.token) {
          this.sessionService.setAuthToken(response.token);
        }
        // Fetch restaurant details to get ID
        this.restaurantService.getRestaurantByEmail(this.loginData.restaurantEmail).subscribe({
          next: (restaurant) => {
            this.sessionService.setRestaurantId(restaurant.restaurantId);
            alert('Restaurant login successful!');
            this.router.navigate(['/restaurant/dashboard']);
          },
          error: (error) => {
            console.error('Error fetching restaurant details:', error);
            alert('Login successful but unable to load restaurant details. Please try again.');
          }
        });
      },
      error: (error) => {
        console.error('Restaurant login error:', error);
        alert('Invalid restaurant credentials. Please try again.');
      }
    });
  }
}
