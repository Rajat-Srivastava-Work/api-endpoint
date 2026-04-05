import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { RestaurantService } from '../../services/restaurant.service';
import { CartService } from '../../services/cart.service';
import { CustomerSessionService } from '../../services/customer-session.service';
import { RestaurantViewDto } from '../../models/restaurant.model';
import { Item } from '../../models/item.model';

declare var bootstrap: any; // Declare Bootstrap

@Component({
  selector: 'app-restaurant-list',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './restaurant-list.component.html',
  styleUrls: ['./restaurant-list.component.css']
})
export class RestaurantListComponent implements OnInit {
  restaurants: RestaurantViewDto[] = [];
  selectedRestaurant: RestaurantViewDto | null = null;
  restaurantItems: Item[] = [];
  isLoadingMenu: boolean = false;

  constructor(
    private restaurantService: RestaurantService,
    private cartService: CartService,
    private sessionService: CustomerSessionService
  ) { }

  ngOnInit(): void {
    this.loadRestaurants();
  }

  loadRestaurants(): void {
    this.restaurantService.getAllRestaurants().subscribe({
      next: (data) => this.restaurants = data,
      error: (error) => console.error('Error loading restaurants', error)
    });
  }

  viewRestaurant(restaurant: RestaurantViewDto): void {
    this.selectedRestaurant = restaurant;
    this.isLoadingMenu = true;
    this.restaurantItems = [];

    // Show modal
    const modalElement = document.getElementById('restaurantMenuModal');
    if (modalElement) {
      const modal = new bootstrap.Modal(modalElement);
      modal.show();
    }

    // Load restaurant items
    this.restaurantService.getItemsForRestaurant(restaurant.restaurantId).subscribe({
      next: (items) => {
        this.restaurantItems = items;
        this.isLoadingMenu = false;
      },
      error: (error) => {
        console.error('Error loading restaurant items', error);
        this.isLoadingMenu = false;
        this.restaurantItems = [];
      }
    });
  }

  addToCart(item: Item): void {
    const customerId = this.sessionService.getCustomerId();
    if (!customerId) {
      alert('Please login as a customer to add items to cart.');
      return;
    }

    if (item.quantity <= 0) {
      alert('This item is out of stock.');
      return;
    }

    this.cartService.addToCart(customerId, item.itemId, 1).subscribe({
      next: (response) => {
        alert(`${item.itemName} added to cart successfully!`);
      },
      error: (error) => {
        console.error('Error adding item to cart', error);
        alert('Failed to add item to cart. Please try again.');
      }
    });
  }
}