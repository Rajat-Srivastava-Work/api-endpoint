import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class RestaurantSessionService {
  private readonly emailKey = 'restaurantEmail';
  private readonly restaurantIdKey = 'restaurantId';
  private readonly authTokenKey = 'authToken';

  getRestaurantEmail(): string | null {
    return localStorage.getItem(this.emailKey);
  }

  setRestaurantEmail(email: string): void {
    localStorage.setItem(this.emailKey, email);
  }

  getRestaurantId(): number | null {
    const rawId = localStorage.getItem(this.restaurantIdKey);
    return rawId ? Number(rawId) : null;
  }

  setRestaurantId(id: number): void {
    localStorage.setItem(this.restaurantIdKey, String(id));
  }

  getAuthToken(): string | null {
    return localStorage.getItem(this.authTokenKey);
  }

  setAuthToken(token: string): void {
    localStorage.setItem(this.authTokenKey, token);
  }

  clear(): void {
    localStorage.removeItem(this.emailKey);
    localStorage.removeItem(this.restaurantIdKey);
    localStorage.removeItem(this.authTokenKey);
  }
}
