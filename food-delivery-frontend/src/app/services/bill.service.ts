import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Bill, BillPaymentRequest } from '../models/bill.model';

@Injectable({
  providedIn: 'root'
})
export class BillService {
  private apiUrl = 'http://localhost:8080/api/bills';

  constructor(private http: HttpClient) { }

  generateBill(orderId: number): Observable<Bill> {
    return this.http.post<Bill>(`${this.apiUrl}/${orderId}`, {});
  }

  getBillByOrderId(orderId: number): Observable<Bill> {
    return this.http.get<Bill>(`${this.apiUrl}/order/${orderId}`);
  }

  getBillsByCustomer(customerId: number): Observable<Bill[]> {
    return this.http.get<Bill[]>(`${this.apiUrl}/customer/${customerId}`);
  }

  getPaymentOptions(): Observable<string[]> {
    return this.http.get<string[]>(`${this.apiUrl}/payment-options`);
  }

  payBill(billId: number, paymentRequest: BillPaymentRequest): Observable<Bill> {
    return this.http.put<Bill>(`${this.apiUrl}/${billId}/pay`, paymentRequest);
  }

  updatePaymentStatus(billId: number, status: string): Observable<Bill> {
    return this.http.put<Bill>(`${this.apiUrl}/${billId}/status?status=${status}`, {});
  }
}