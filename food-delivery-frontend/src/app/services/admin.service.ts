import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class AdminService {
  private apiUrl = 'http://localhost:8080/api/admin';

  constructor(private http: HttpClient) { }

  private getHeaders(): HttpHeaders {
    const token = localStorage.getItem('adminToken');
    return new HttpHeaders({
      'Authorization': `Bearer ${token}`,
      'Content-Type': 'application/json'
    });
  }

  // Get all restaurants
  getAllRestaurants(): Observable<any> {
    return this.http.get(`${this.apiUrl}/restaurants`, { headers: this.getHeaders() });
  }

  // Get all customers
  getAllCustomers(): Observable<any> {
    return this.http.get(`${this.apiUrl}/customers`, { headers: this.getHeaders() });
  }

  // Approve restaurant
  approveRestaurant(restaurantId: number): Observable<any> {
    return this.http.put(`${this.apiUrl}/restaurants/${restaurantId}/approve`, {}, { headers: this.getHeaders() });
  }

  // Reject restaurant
  rejectRestaurant(restaurantId: number): Observable<any> {
    return this.http.put(`${this.apiUrl}/restaurants/${restaurantId}/reject`, {}, { headers: this.getHeaders() });
  }

  // Delete restaurant
  deleteRestaurant(restaurantId: number): Observable<any> {
    return this.http.delete(`${this.apiUrl}/restaurants/${restaurantId}`, { headers: this.getHeaders() });
  }

  // Delete customer
  deleteCustomer(customerId: number): Observable<any> {
    return this.http.delete(`${this.apiUrl}/customers/${customerId}`, { headers: this.getHeaders() });
  }
}
