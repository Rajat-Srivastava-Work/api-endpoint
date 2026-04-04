import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ItemService } from '../../services/item.service';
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

  constructor(private itemService: ItemService) { }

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
}