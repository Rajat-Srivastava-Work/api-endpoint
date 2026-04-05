import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { ItemService } from '../../services/item.service';
import { RestaurantService } from '../../services/restaurant.service';
import { RestaurantSessionService } from '../../services/restaurant-session.service';
import { Item } from '../../models/item.model';

@Component({
  selector: 'app-restaurant-view-items',
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './restaurant-view-items.component.html',
  styleUrls: ['./restaurant-view-items.component.css']
})
export class RestaurantViewItemsComponent implements OnInit {
  items: Item[] = [];
  filteredItems: Item[] = [];
  restaurantId: number | null = null;
  searchTerm: string = '';
  selectedCategory: string = '';
  categories: string[] = ['All', 'FastFood', 'Beverages', 'Desserts', 'MainCourse', 'Appetizers', 'Sides'];
  isLoading: boolean = false;
  errorMessage: string = '';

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
          this.loadItems();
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
      this.errorMessage = 'Please log in to view your menu.';
      return;
    }

    this.restaurantService.getRestaurantByEmail(restaurantEmail).subscribe({
      next: (restaurant) => {
        this.restaurantId = restaurant.restaurantId;
        this.sessionService.setRestaurantId(restaurant.restaurantId);
        this.loadItems();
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

  loadItems() {
    if (this.restaurantId === null) {
      this.errorMessage = 'Restaurant context missing. Please log in again.';
      return;
    }

    this.isLoading = true;
    this.itemService.getItemsByRestaurant(this.restaurantId).subscribe({
      next: (response) => {
        this.items = response;
        this.filteredItems = response;
        this.isLoading = false;
      },
      error: (error) => {
        this.errorMessage = 'Failed to load items. Please try again.';
        this.isLoading = false;
        console.error('Error loading items:', error);
      }
    });
  }

  filterItems() {
    this.filteredItems = this.items.filter(item => {
      const matchesSearch = item.itemName.toLowerCase().includes(this.searchTerm.toLowerCase());
      const matchesCategory = this.selectedCategory === '' || this.selectedCategory === 'All' || item.category === this.selectedCategory;
      return matchesSearch && matchesCategory;
    });
  }

  clearFilters() {
    this.searchTerm = '';
    this.selectedCategory = '';
    this.filteredItems = this.items;
  }

  getTotalValue(): number {
    return this.filteredItems.reduce((total, item) => total + (item.cost * item.quantity), 0);
  }

  getLowStockItems(): Item[] {
    return this.filteredItems.filter(item => item.quantity < 10);
  }
}
