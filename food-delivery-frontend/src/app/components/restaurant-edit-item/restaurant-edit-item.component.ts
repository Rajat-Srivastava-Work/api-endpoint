import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { ItemService } from '../../services/item.service';
import { Item } from '../../models/item.model';

@Component({
  selector: 'app-restaurant-edit-item',
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './restaurant-edit-item.component.html',
  styleUrls: ['./restaurant-edit-item.component.css']
})
export class RestaurantEditItemComponent implements OnInit {
  item: Item = {
    itemId: 0,
    itemName: '',
    category: '',
    quantity: 0,
    cost: 0
  };

  categories: string[] = ['FastFood', 'Beverages', 'Desserts', 'MainCourse', 'Appetizers', 'Sides'];
  successMessage: string = '';
  errorMessage: string = '';
  isLoading: boolean = false;
  isLoadingItem: boolean = true;

  constructor(
    private itemService: ItemService,
    private route: ActivatedRoute,
    private router: Router
  ) {}

  ngOnInit() {
    const itemId = this.route.snapshot.params['id'];
    if (itemId) {
      this.loadItem(+itemId);
    }
  }

  loadItem(itemId: number) {
    this.itemService.getItemById(itemId).subscribe({
      next: (response) => {
        this.item = response;
        this.isLoadingItem = false;
      },
      error: (error) => {
        this.errorMessage = 'Failed to load item details. Please try again.';
        this.isLoadingItem = false;
        console.error('Error loading item:', error);
      }
    });
  }

  onSubmit() {
    if (!this.item.itemName || !this.item.category || this.item.quantity <= 0 || this.item.cost <= 0) {
      this.errorMessage = 'Please fill in all required fields with valid values.';
      return;
    }

    this.isLoading = true;
    this.errorMessage = '';
    this.successMessage = '';

    this.itemService.updateItem(this.item.itemId, this.item).subscribe({
      next: (response) => {
        this.successMessage = 'Food item updated successfully!';
        this.isLoading = false;
        // Redirect after 2 seconds
        setTimeout(() => {
          this.router.navigate(['/restaurant/manage-items']);
        }, 2000);
      },
      error: (error) => {
        this.errorMessage = 'Failed to update food item. Please try again.';
        this.isLoading = false;
        console.error('Error updating item:', error);
      }
    });
  }
}
