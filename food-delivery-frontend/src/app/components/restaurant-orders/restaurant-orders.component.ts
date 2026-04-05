import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { OrderService } from '../../services/order.service';
import { RestaurantService } from '../../services/restaurant.service';
import { RestaurantSessionService } from '../../services/restaurant-session.service';
import { Order, OrderStatus } from '../../models/order.model';

@Component({
  selector: 'app-restaurant-orders',
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './restaurant-orders.component.html',
  styleUrls: ['./restaurant-orders.component.css']
})
export class RestaurantOrdersComponent implements OnInit {
  orders: Order[] = [];
  restaurantId: number | null = null;
  isLoading: boolean = true;
  errorMessage: string = '';
  selectedStatus: OrderStatus | 'all' = 'all';

  orderStatuses: OrderStatus[] = Object.values(OrderStatus);
  orderStatus = OrderStatus;

  constructor(
    private orderService: OrderService,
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
          this.loadOrders();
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
      this.errorMessage = 'Please log in to view orders.';
      return;
    }

    this.restaurantService.getRestaurantByEmail(restaurantEmail).subscribe({
      next: (restaurant) => {
        this.restaurantId = restaurant.restaurantId;
        this.sessionService.setRestaurantId(restaurant.restaurantId);
        this.loadOrders();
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

  loadOrders() {
    if (this.restaurantId === null) {
      this.errorMessage = 'Restaurant context missing. Please log in again.';
      this.isLoading = false;
      return;
    }

    this.isLoading = true;
    this.orderService.getOrdersByRestaurant(this.restaurantId).subscribe({
      next: (response) => {
        this.orders = response;
        this.isLoading = false;
      },
      error: (error) => {
        this.errorMessage = 'Failed to load orders. Please try again.';
        this.isLoading = false;
        console.error('Error loading orders:', error);
      }
    });
  }

  getFilteredOrders() {
    if (this.selectedStatus === 'all') {
      return this.orders;
    }
    return this.orders.filter(order => order.status === this.selectedStatus);
  }

  getStatusBadgeClass(status: OrderStatus): string {
    switch (status) {
      case OrderStatus.PLACED:
        return 'bg-primary';
      case OrderStatus.PENDING:
        return 'bg-warning';
      case OrderStatus.CONFIRMED:
        return 'bg-info';
      case OrderStatus.DELIVERED:
        return 'bg-success';
      case OrderStatus.CANCELLED:
        return 'bg-danger';
      default:
        return 'bg-secondary';
    }
  }

  updateOrderStatus(order: Order, newStatus: OrderStatus) {
    if (confirm(`Are you sure you want to change the order status to ${newStatus}?`)) {
      this.orderService.updateOrderStatus(order.orderId, newStatus).subscribe({
        next: (updatedOrder) => {
          // Update the order in the local array
          const index = this.orders.findIndex(o => o.orderId === order.orderId);
          if (index !== -1) {
            this.orders[index] = updatedOrder;
          }
        },
        error: (error) => {
          this.errorMessage = 'Failed to update order status. Please try again.';
          console.error('Error updating order status:', error);
          setTimeout(() => this.errorMessage = '', 3000);
        }
      });
    }
  }

  getTotalRevenue(): number {
    return this.orders
      .filter(order => order.status === OrderStatus.DELIVERED)
      .reduce((total, order) => total + order.totalAmount, 0);
  }

  getPendingOrdersCount(): number {
    return this.orders.filter(order =>
      order.status === OrderStatus.PLACED || order.status === OrderStatus.PENDING
    ).length;
  }

  getCompletedOrdersCount(): number {
    return this.orders.filter(order => order.status === OrderStatus.DELIVERED).length;
  }
}
