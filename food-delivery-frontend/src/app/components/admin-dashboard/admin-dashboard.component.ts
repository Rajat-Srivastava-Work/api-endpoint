import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { AdminService } from '../../services/admin.service';

@Component({
  selector: 'app-admin-dashboard',
  imports: [CommonModule],
  templateUrl: './admin-dashboard.component.html',
  styleUrl: './admin-dashboard.component.css'
})
export class AdminDashboardComponent implements OnInit {
  restaurants: any[] = [];
  customers: any[] = [];
  pendingRestaurants = 0;

  constructor(
    private adminService: AdminService,
    private router: Router
  ) { }

  ngOnInit(): void {
    this.loadRestaurants();
    this.loadCustomers();
  }

  loadRestaurants(): void {
    this.adminService.getAllRestaurants().subscribe({
      next: (data) => {
        this.restaurants = data;
        this.pendingRestaurants = this.restaurants.filter(r => r.authorizationStatus === 'PENDING').length;
      },
      error: (error) => {
        console.error('Error loading restaurants:', error);
        if (error.status === 403) {
          this.router.navigate(['/admin/login']);
        }
      }
    });
  }

  loadCustomers(): void {
    this.adminService.getAllCustomers().subscribe({
      next: (data) => {
        this.customers = data;
      },
      error: (error) => {
        console.error('Error loading customers:', error);
        if (error.status === 403) {
          this.router.navigate(['/admin/login']);
        }
      }
    });
  }

  approveRestaurant(restaurantId: number): void {
    if (confirm('Are you sure you want to approve this restaurant?')) {
      this.adminService.approveRestaurant(restaurantId).subscribe({
        next: (response) => {
          alert('Restaurant approved successfully!');
          this.loadRestaurants();
        },
        error: (error) => {
          console.error('Error approving restaurant:', error);
          alert('Failed to approve restaurant. Please try again.');
        }
      });
    }
  }

  rejectRestaurant(restaurantId: number): void {
    if (confirm('Are you sure you want to reject this restaurant?')) {
      this.adminService.rejectRestaurant(restaurantId).subscribe({
        next: (response) => {
          alert('Restaurant rejected successfully!');
          this.loadRestaurants();
        },
        error: (error) => {
          console.error('Error rejecting restaurant:', error);
          alert('Failed to reject restaurant. Please try again.');
        }
      });
    }
  }

  deleteRestaurant(restaurantId: number): void {
    if (confirm('Are you sure you want to delete this restaurant? This action cannot be undone.')) {
      this.adminService.deleteRestaurant(restaurantId).subscribe({
        next: (response) => {
          alert('Restaurant deleted successfully!');
          this.loadRestaurants();
        },
        error: (error) => {
          console.error('Error deleting restaurant:', error);
          alert('Failed to delete restaurant. Please try again.');
        }
      });
    }
  }

  deleteCustomer(customerId: number): void {
    if (confirm('Are you sure you want to delete this customer? This action cannot be undone.')) {
      this.adminService.deleteCustomer(customerId).subscribe({
        next: (response) => {
          alert('Customer deleted successfully!');
          this.loadCustomers();
        },
        error: (error) => {
          console.error('Error deleting customer:', error);
          alert('Failed to delete customer. Please try again.');
        }
      });
    }
  }

  logout(): void {
    localStorage.removeItem('adminToken');
    localStorage.removeItem('adminEmail');
    this.router.navigate(['/admin']);
  }
}
