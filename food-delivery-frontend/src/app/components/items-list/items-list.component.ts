import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { ItemService } from '../../services/item.service';
import { CartService } from '../../services/cart.service';
import { CustomerSessionService } from '../../services/customer-session.service';
import { Item } from '../../models/item.model';

@Component({
  selector: 'app-items-list',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './items-list.component.html',
  styleUrls: ['./items-list.component.css']
})
export class ItemsListComponent implements OnInit {
  items: Item[] = [];
  selectedCategory: string = '';

  constructor(
    private itemService: ItemService,
    private cartService: CartService,
    private sessionService: CustomerSessionService,
    private router: Router
  ) { }

  ngOnInit(): void {
    this.loadItems();
  }

  loadItems(): void {
    this.itemService.getAllItems().subscribe({
      next: (data) => this.items = data,
      error: (error) => console.error('Error loading items', error)
    });
  }

  filterByCategory(category: string): void {
    if (category) {
      this.itemService.getItemsByCategory(category).subscribe({
        next: (data) => this.items = data,
        error: (error) => console.error('Error filtering items', error)
      });
    } else {
      this.loadItems();
    }
  }

  addToCart(item: Item): void {
    const customerId = this.sessionService.getCustomerId();
    if (!customerId) {
      alert('Please log in as a customer to add items to the cart.');
      this.router.navigate(['/customer/login']);
      return;
    }

    if (item.quantity <= 0) {
      alert('This item is currently out of stock.');
      return;
    }

    this.cartService.addToCart(customerId, item.itemId, 1).subscribe({
      next: () => {
        alert(`${item.itemName} was added to your cart.`);
      },
      error: (error) => {
        console.error('Error adding item to cart', error);
        alert('Unable to add item to cart. Please try again.');
      }
    });
  }
}