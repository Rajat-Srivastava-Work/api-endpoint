import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { OrderService } from '../../services/order.service';
import { CustomerSessionService } from '../../services/customer-session.service';
import { Order } from '../../models/order.model';

@Component({
  selector: 'app-order-history',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './order-history.component.html',
  styleUrls: ['./order-history.component.css']
})
export class OrderHistoryComponent implements OnInit {
  orders: Order[] = [];
  customerId: number | null = null;
  errorMessage = '';

  constructor(
    private orderService: OrderService,
    private sessionService: CustomerSessionService,
    private router: Router
  ) { }

  ngOnInit(): void {
    this.customerId = this.sessionService.getCustomerId();
    if (!this.customerId) {
      this.errorMessage = 'Please log in as a customer to view order history.';
      return;
    }
    this.loadOrders();
  }

  loadOrders(): void {
    if (!this.customerId) {
      return;
    }
    this.orderService.getOrdersByCustomer(this.customerId).subscribe({
      next: (data) => this.orders = data,
      error: (error) => {
        this.errorMessage = 'Error loading orders. Please try again.';
        console.error('Error loading orders', error);
      }
    });
  }
}