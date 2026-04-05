import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { AddItemRequest, Item } from '../models/item.model';
 
@Injectable({
  providedIn: 'root'
})
export class ItemService {
  private apiUrl = 'http://localhost:8080/api/items';
 
  constructor(private http: HttpClient) { }
 
  getAllItems(): Observable<Item[]> {
    return this.http.get<Item[]>(this.apiUrl);
  }
 
  getItemById(id: number): Observable<Item> {
    return this.http.get<Item>(`${this.apiUrl}/${id}`);
  }
 
  createItem(item: Item): Observable<Item> {
    return this.http.post<Item>(this.apiUrl, item);
  }
 
  createItemForRestaurant(restaurantId: number, item: AddItemRequest): Observable<Item> {
    return this.http.post<Item>(`${this.apiUrl}/restaurant/${restaurantId}`, item);
  }
 
  updateItem(id: number, item: Item): Observable<Item> {
    return this.http.put<Item>(`${this.apiUrl}/${id}`, item);
  }
 
  deleteItem(id: number): Observable<string> {
    return this.http.delete<string>(`${this.apiUrl}/${id}`);
  }
 
  getItemsByCategory(category: string): Observable<Item[]> {
    return this.http.get<Item[]>(`${this.apiUrl}/category/${category}`);
  }
 
  getItemsByRestaurant(restaurantId: number): Observable<Item[]> {
    return this.http.get<Item[]>(`${this.apiUrl}/restaurant/${restaurantId}`);
  }
 
  searchItemsByName(itemName: string): Observable<Item[]> {
    return this.http.get<Item[]>(`${this.apiUrl}/search/${itemName}`);
  }
}