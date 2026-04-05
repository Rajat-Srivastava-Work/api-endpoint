import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, Router } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { BillService } from '../../services/bill.service';
import { Bill, BillPaymentRequest } from '../../models/bill.model';

@Component({
  selector: 'app-billing',
  imports: [CommonModule, FormsModule],
  templateUrl: './billing.component.html',
  styleUrl: './billing.component.css'
})
export class BillingComponent implements OnInit {
  bill: Bill | null = null;
  paymentOptions: string[] = [];
  selectedPaymentMethod: string = '';
  loading = false;
  errorMessage = '';

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private billService: BillService
  ) { }

  ngOnInit(): void {
    const orderId = this.route.snapshot.params['orderId'];
    if (orderId) {
      this.loadBill(+orderId);
      this.loadPaymentOptions();
    }
  }

  loadBill(orderId: number): void {
    this.loading = true;
    this.billService.getBillByOrderId(orderId).subscribe({
      next: (bill) => {
        this.bill = bill;
        this.loading = false;
      },
      error: (error) => {
        this.errorMessage = 'Error loading bill. Please try again.';
        this.loading = false;
        console.error('Error loading bill', error);
      }
    });
  }

  loadPaymentOptions(): void {
    this.billService.getPaymentOptions().subscribe({
      next: (options) => this.paymentOptions = options,
      error: (error) => console.error('Error loading payment options', error)
    });
  }

  payBill(): void {
    if (!this.bill || !this.selectedPaymentMethod) {
      this.errorMessage = 'Please select a payment method.';
      return;
    }

    this.loading = true;
    const paymentRequest: BillPaymentRequest = {
      paymentMethod: this.selectedPaymentMethod as 'CASH_ON_DELIVERY' | 'ONLINE' | 'UPI'
    };

    this.billService.payBill(this.bill.billId, paymentRequest).subscribe({
      next: (updatedBill) => {
        this.bill = updatedBill;
        this.loading = false;
        alert('Payment successful!');
        this.router.navigate(['/customer/dashboard']);
      },
      error: (error) => {
        this.errorMessage = 'Payment failed. Please try again.';
        this.loading = false;
        console.error('Payment error', error);
      }
    });
  }

  goToDashboard(): void {
    this.router.navigate(['/customer/dashboard']);
  }
}
