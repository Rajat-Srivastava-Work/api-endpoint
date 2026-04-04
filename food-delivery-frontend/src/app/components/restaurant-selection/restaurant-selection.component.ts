import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-restaurant-selection',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './restaurant-selection.component.html',
  styleUrls: ['./restaurant-selection.component.css']
})
export class RestaurantSelectionComponent {}
