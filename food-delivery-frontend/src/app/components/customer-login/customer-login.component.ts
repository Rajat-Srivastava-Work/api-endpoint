import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../../services/auth.service';
import { CustomerSessionService } from '../../services/customer-session.service';

@Component({
  selector: 'app-customer-login',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './customer-login.component.html',
  styleUrls: ['./customer-login.component.css']
})
export class CustomerLoginComponent {
  loginData = {
    email: '',
    password: ''
  };
  errorMessage = '';

  constructor(
    private authService: AuthService,
    private sessionService: CustomerSessionService,
    private router: Router
  ) { }

  onSubmit(): void {
    this.errorMessage = '';
    this.authService.loginCustomer(this.loginData).subscribe({
      next: (response) => {
        this.sessionService.setCustomerEmail(response.email);
        this.sessionService.setAuthToken(response.token);

        if (response.customerId) {
          this.sessionService.setCustomerId(response.customerId);
          this.router.navigate(['/customer/dashboard']);
        } else {
          this.errorMessage = 'Login succeeded, but customer details are missing. Please try again.';
          console.error('Missing customerId in login response:', response);
        }
      },
      error: (error) => {
        this.errorMessage = 'Invalid email or password. Please try again.';
        console.error('Login error:', error);
      }
    });
  }
}
