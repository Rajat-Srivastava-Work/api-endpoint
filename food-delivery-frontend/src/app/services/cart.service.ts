import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { FoodCart } from '../models/cart.model';
import { Item } from '../models/item.model';

@Injectable({
  providedIn: 'root'
})
export class CartService {
  private apiUrl = 'http://localhost:8080/api/cart';

  constructor(private http: HttpClient) { }

  addToCart(customerId: number, itemId: number, quantity: number): Observable<FoodCart> {
    const body = { itemId, quantity };
    return this.http.post<FoodCart>(`${this.apiUrl}/add/${customerId}`, body);
  }

  getCart(customerId: number): Observable<FoodCart> {
    return this.http.get<FoodCart>(`${this.apiUrl}/${customerId}`);
  }

  viewCart(customerId: number): Observable<FoodCart> {
    return this.http.get<FoodCart>(`${this.apiUrl}/view/${customerId}`);
  }

  getCartItems(customerId: number): Observable<Item[]> {
    return this.http.get<Item[]>(`${this.apiUrl}/items/${customerId}`);
  }

  clearCart(customerId: number): Observable<string> {
    return this.http.delete<string>(`${this.apiUrl}/clear/${customerId}`);
  }
}