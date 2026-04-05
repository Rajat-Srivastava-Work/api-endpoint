import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { ItemService } from '../../services/item.service';
import { RestaurantService } from '../../services/restaurant.service';
import { RestaurantSessionService } from '../../services/restaurant-session.service';
import { AddItemRequest, Item } from '../../models/item.model';
 
@Component({
  selector: 'app-restaurant-add-item',
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './restaurant-add-item.component.html',
  styleUrls: ['./restaurant-add-item.component.css']
})
export class RestaurantAddItemComponent implements OnInit {
  item: AddItemRequest = {
    itemName: '',
    category: '',
    quantity: 0,
    cost: 0
  };
 
  restaurantId: number | null = null;
  categories: string[] = ['FastFood', 'Beverages', 'Desserts', 'MainCourse', 'Appetizers', 'Sides'];
  successMessage: string = '';
  errorMessage: string = '';
  isLoading: boolean = false;
 
  constructor(
    private itemService: ItemService,
    private restaurantService: RestaurantService,
    private sessionService: RestaurantSessionService,
    private router: Router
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
      this.errorMessage = 'Please log in before adding menu items.';
      return;
    }
 
    this.restaurantService.getRestaurantByEmail(restaurantEmail).subscribe({
      next: (restaurant) => {
        this.restaurantId = restaurant.restaurantId;
        this.sessionService.setRestaurantId(restaurant.restaurantId);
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
 
  onSubmit() {
    if (!this.item.itemName || !this.item.category || this.item.quantity <= 0 || this.item.cost <= 0) {
      this.errorMessage = 'Please fill in all required fields with valid values.';
      return;
    }
 
    if (!this.restaurantId) {
      this.errorMessage = 'Restaurant context missing. Please log in again.';
      return;
    }
 
    this.isLoading = true;
    this.errorMessage = '';
    this.successMessage = '';
 
    this.itemService.createItemForRestaurant(this.restaurantId, this.item).subscribe({
      next: (response) => {
        this.successMessage = 'Food item added successfully!';
        this.isLoading = false;
        // Reset form
        this.item = {
          itemName: '',
          category: '',
          quantity: 0,
          cost: 0
        };
        // Redirect after 2 seconds
        setTimeout(() => {
          this.router.navigate(['/restaurant/manage-items']);
        }, 2000);
      },
      error: (error) => {
        this.errorMessage = 'Failed to add food item. Please try again.';
        this.isLoading = false;
        console.error('Error adding item:', error);
      }
    });
  }
}
 