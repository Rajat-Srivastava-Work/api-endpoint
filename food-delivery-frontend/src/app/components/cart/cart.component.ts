import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { CartService } from '../../services/cart.service';
import { OrderService } from '../../services/order.service';
import { BillService } from '../../services/bill.service';
import { CustomerSessionService } from '../../services/customer-session.service';
import { Item } from '../../models/item.model';

@Component({
  selector: 'app-cart',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './cart.component.html',
  styleUrls: ['./cart.component.css']
})
export class CartComponent implements OnInit {
  cartItems: Item[] = [];
  customerId: number | null = null;
  orderConfirmation = '';
  errorMessage = '';
  loading = false;

  constructor(
    private cartService: CartService,
    private orderService: OrderService,
    private billService: BillService,
    private sessionService: CustomerSessionService,
    private router: Router
  ) { }

  ngOnInit(): void {
    this.customerId = this.sessionService.getCustomerId();
    if (!this.customerId) {
      this.errorMessage = 'Please log in as a customer to view your cart.';
      return;
    }
    this.loadCart();
  }

  loadCart(): void {
    if (!this.customerId) {
      return;
    }
    this.cartService.getCartItems(this.customerId).subscribe({
      next: (data) => this.cartItems = data,
      error: (error) => {
        this.errorMessage = 'Error loading cart. Please try again.';
        console.error('Error loading cart', error);
      }
    });
  }

  clearCart(): void {
    if (!this.customerId) {
      this.router.navigate(['/customer/login']);
      return;
    }
    this.cartService.clearCart(this.customerId).subscribe({
      next: () => {
        alert('Cart cleared');
        this.cartItems = [];
      },
      error: (error) => {
        this.errorMessage = 'Error clearing cart. Please try again.';
        console.error('Error clearing cart', error);
      }
    });
  }

  checkout(): void {
    if (!this.customerId) {
      this.router.navigate(['/customer/login']);
      return;
    }

    this.loading = true;
    this.orderService.placeOrder(this.customerId).subscribe({
      next: (order) => {
        this.orderConfirmation = `Order placed successfully. Order ID: ${order.orderId}`;
        this.cartItems = [];
        this.cartService.clearCart(this.customerId!).subscribe();
        // Generate bill
        this.billService.generateBill(order.orderId).subscribe({
          next: () => {
            // Redirect to billing page
            this.router.navigate(['/billing', order.orderId]);
          },
          error: (error) => {
            this.errorMessage = 'Order placed but failed to generate bill. Please contact support.';
            console.error('Bill generation error:', error);
          }
        });
      },
      error: (error) => {
        this.errorMessage = 'Error placing order. Please try again.';
        console.error('Checkout error:', error);
      },
      complete: () => {
        this.loading = false;
      }
    });
  }

  getTotalPrice(): number {
    return this.cartItems.reduce((total, item) => total + item.cost, 0);
  }
}