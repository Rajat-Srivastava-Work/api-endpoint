import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-restaurant-reports',
  imports: [CommonModule, RouterLink],
  templateUrl: './restaurant-reports.component.html',
  styleUrls: ['./restaurant-reports.component.css']
})
export class RestaurantReportsComponent {
  reportTypes = [
    {
      id: 'sales',
      title: 'Sales Report',
      description: 'Detailed sales performance and revenue analysis',
      icon: 'fas fa-chart-line',
      available: true
    },
    {
      id: 'inventory',
      title: 'Inventory Report',
      description: 'Current stock levels and inventory management',
      icon: 'fas fa-boxes',
      available: true
    },
    {
      id: 'orders',
      title: 'Order Report',
      description: 'Order history and fulfillment analysis',
      icon: 'fas fa-shopping-cart',
      available: true
    },
    {
      id: 'customers',
      title: 'Customer Report',
      description: 'Customer behavior and preferences analysis',
      icon: 'fas fa-users',
      available: false
    },
    {
      id: 'financial',
      title: 'Financial Report',
      description: 'Profit and loss statements',
      icon: 'fas fa-money-bill-wave',
      available: false
    }
  ];

  generateReport(reportType: string) {
    // In a real application, this would generate and download a report
    alert(`Generating ${reportType} report...\n\nThis feature will be implemented in the next version.`);
  }

  exportData(format: string) {
    // In a real application, this would export data in the specified format
    alert(`Exporting data as ${format.toUpperCase()}...\n\nThis feature will be implemented in the next version.`);
  }
}
