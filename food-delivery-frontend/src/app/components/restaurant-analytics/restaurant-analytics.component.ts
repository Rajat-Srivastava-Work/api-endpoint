import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { OrderService } from '../../services/order.service';
import { ItemService } from '../../services/item.service';
import { RestaurantService } from '../../services/restaurant.service';
import { RestaurantSessionService } from '../../services/restaurant-session.service';
import { Order, OrderStatus } from '../../models/order.model';
import { Item } from '../../models/item.model';

@Component({
  selector: 'app-restaurant-analytics',
  imports: [CommonModule, RouterLink],
  templateUrl: './restaurant-analytics.component.html',
  styleUrls: ['./restaurant-analytics.component.css']
})
export class RestaurantAnalyticsComponent implements OnInit {
  orders: Order[] = [];
  items: Item[] = [];
  restaurantId: number | null = null;
  isLoading: boolean = true;
  errorMessage: string = '';

  constructor(
    private orderService: OrderService,
    private itemService: ItemService,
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
          this.loadAnalyticsData();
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
      this.errorMessage = 'Please log in to view analytics.';
      this.isLoading = false;
      return;
    }

    this.restaurantService.getRestaurantByEmail(restaurantEmail).subscribe({
      next: (restaurant) => {
        this.restaurantId = restaurant.restaurantId;
        this.sessionService.setRestaurantId(restaurant.restaurantId);
        this.loadAnalyticsData();
      },
      error: (error) => {
        this.errorMessage = 'Unable to resolve restaurant context. Please log in again.';
        console.error('Error resolving restaurant context:', error);
        this.isLoading = false;
        // Clear session and redirect to login
        this.sessionService.clear();
        setTimeout(() => {
          // Could redirect but since this is analytics, just show error
        }, 2000);
      }
    });
  }

  loadAnalyticsData() {
    if (!this.restaurantId) {
      this.errorMessage = 'Restaurant context not available.';
      this.isLoading = false;
      return;
    }

    this.isLoading = true;

    // Load orders and items in parallel
    Promise.all([
      this.orderService.getOrdersByRestaurant(this.restaurantId).toPromise(),
      this.itemService.getItemsByRestaurant(this.restaurantId).toPromise()
    ]).then(([orders, items]) => {
      this.orders = orders || [];
      this.items = items || [];
      this.isLoading = false;
    }).catch((error) => {
      this.errorMessage = 'Failed to load analytics data. Please try again.';
      this.isLoading = false;
      console.error('Error loading analytics:', error);
    });
  }

  getTotalOrders(): number {
    return this.orders.length;
  }

  getTotalRevenue(): number {
    return this.orders
      .filter(order => order.status === OrderStatus.DELIVERED)
      .reduce((total, order) => total + order.totalAmount, 0);
  }

  getPendingOrders(): number {
    return this.orders.filter(order =>
      order.status === OrderStatus.PLACED || order.status === OrderStatus.PENDING
    ).length;
  }

  getCompletedOrders(): number {
    return this.orders.filter(order => order.status === OrderStatus.DELIVERED).length;
  }

  getCancelledOrders(): number {
    return this.orders.filter(order => order.status === OrderStatus.CANCELLED).length;
  }

  getTotalItems(): number {
    return this.items.length;
  }

  getTotalInventoryValue(): number {
    return this.items.reduce((total, item) => total + (item.cost * item.quantity), 0);
  }

  getLowStockItems(): number {
    return this.items.filter(item => item.quantity < 10).length;
  }

  getAverageOrderValue(): number {
    if (this.orders.length === 0) return 0;
    return this.getTotalRevenue() / this.getCompletedOrders() || 0;
  }

  getTopSellingItems(): Item[] {
    // This is a simplified version - in a real app, you'd track item sales
    return this.items.slice(0, 5);
  }

  getRevenueByStatus(): { status: string; amount: number; count: number }[] {
    const statusGroups = this.orders.reduce((acc, order) => {
      if (!acc[order.status]) {
        acc[order.status] = { amount: 0, count: 0 };
      }
      acc[order.status].amount += order.totalAmount;
      acc[order.status].count += 1;
      return acc;
    }, {} as Record<string, { amount: number; count: number }>);

    return Object.entries(statusGroups).map(([status, data]) => ({
      status,
      amount: data.amount,
      count: data.count
    }));
  }
}
