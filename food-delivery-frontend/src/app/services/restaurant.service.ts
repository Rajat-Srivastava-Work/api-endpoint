import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Restaurant, RestaurantViewDto } from '../models/restaurant.model';
import { Item } from '../models/item.model';
import { ForgetPasswordRequest } from '../models/auth.model';

@Injectable({
  providedIn: 'root'
})
export class RestaurantService {
  private apiUrl = 'http://localhost:8080/api/restaurants';

  constructor(private http: HttpClient) { }

  getAllRestaurants(): Observable<RestaurantViewDto[]> {
    return this.http.get<RestaurantViewDto[]>(this.apiUrl);
  }

  getRestaurantById(id: number): Observable<RestaurantViewDto> {
    return this.http.get<RestaurantViewDto>(`${this.apiUrl}/view/${id}`);
  }

  getRestaurantByEmail(email: string): Observable<RestaurantViewDto> {
    return this.http.get<RestaurantViewDto>(`${this.apiUrl}/email/${encodeURIComponent(email)}`);
  }

  getRestaurantsByCity(city: string): Observable<RestaurantViewDto[]> {
    return this.http.get<RestaurantViewDto[]>(`${this.apiUrl}/city/${city}`);
  }

  createRestaurant(restaurant: Restaurant): Observable<Restaurant> {
    return this.http.post<Restaurant>(this.apiUrl, restaurant);
  }

  loginRestaurant(loginData: { restaurantEmail: string; password: string }): Observable<any> {
    return this.http.post<any>('http://localhost:8080/auth/login/restaurant', loginData);
  }
  
  resetPasswordRestaurant(data: ForgetPasswordRequest): Observable<any> {
    return this.http.post<any>('http://localhost:8080/auth/reset-password/restaurant', data);
  }

  updateRestaurant(id: number, restaurant: Restaurant): Observable<Restaurant> {
    return this.http.put<Restaurant>(`${this.apiUrl}/update/${id}`, restaurant);
  }

  deleteRestaurant(id: number): Observable<string> {
    return this.http.delete<string>(`${this.apiUrl}/delete/${id}`);
  }

  addItemToRestaurant(restaurantId: number, item: Item): Observable<Item> {
    return this.http.post<Item>(`${this.apiUrl}/${restaurantId}/items`, item);
  }

  getItemsForRestaurant(restaurantId: number): Observable<Item[]> {
    return this.http.get<Item[]>(`${this.apiUrl}/${restaurantId}/items`);
  }
}