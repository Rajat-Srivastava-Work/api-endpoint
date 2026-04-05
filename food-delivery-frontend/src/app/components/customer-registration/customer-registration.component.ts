import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../../services/auth.service';
import { Customer } from '../../models/customer.model';

@Component({
  selector: 'app-customer-registration',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './customer-registration.component.html',
  styleUrls: ['./customer-registration.component.css']
})
export class CustomerRegistrationComponent {
  customer: Customer = {
    customerid: 0,
    firstName: '',
    lastName: '',
    age: 0,
    mobileNumber: '',
    address: {
      addressId: 0,
      area: '',
      city: '',
      state: '',
      country: '',
      pincode: ''
    },
    email: '',
    password: ''
  };

  constructor(private authService: AuthService, private router: Router) { }

  onSubmit(): void {
    this.authService.registerCustomer(this.customer).subscribe({
      next: () => {
        alert('Customer registered successfully! Please login to continue.');
        this.router.navigate(['/customer/login']);
      },
      error: (error) => {
        alert('Error registering customer. Please verify your details.');
        console.error('Registration error:', error);
      }
    });
  }
}