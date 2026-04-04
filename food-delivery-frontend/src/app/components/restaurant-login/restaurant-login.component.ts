import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { RestaurantService } from '../../services/restaurant.service';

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

  constructor(private restaurantService: RestaurantService, private router: Router) {}

  onSubmit(): void {
    this.restaurantService.loginRestaurant(this.loginData).subscribe({
      next: () => {
        alert('Restaurant login successful!');
        this.router.navigate(['/restaurant/dashboard']);
      },
      error: (error) => {
        console.error('Restaurant login error:', error);
        alert('Invalid restaurant credentials. Please try again.');
      }
    });
  }
}
