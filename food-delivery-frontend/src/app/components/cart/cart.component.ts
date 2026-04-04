import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { CartService } from '../../services/cart.service';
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
  customerId: number = 1; // Should come from auth service

  constructor(private cartService: CartService) { }

  ngOnInit(): void {
    this.loadCart();
  }

  loadCart(): void {
    this.cartService.getCartItems(this.customerId).subscribe({
      next: (data) => this.cartItems = data,
      error: (error) => console.error('Error loading cart', error)
    });
  }

  clearCart(): void {
    this.cartService.clearCart(this.customerId).subscribe({
      next: () => {
        alert('Cart cleared');
        this.cartItems = [];
      },
      error: (error) => console.error('Error clearing cart', error)
    });
  }

  getTotalPrice(): number {
    return this.cartItems.reduce((total, item) => total + item.cost, 0);
  }
}