import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class CustomerSessionService {
  private readonly emailKey = 'customerEmail';
  private readonly customerIdKey = 'customerId';
  private readonly authTokenKey = 'customerAuthToken';

  getCustomerEmail(): string | null {
    return localStorage.getItem(this.emailKey);
  }

  setCustomerEmail(email: string): void {
    localStorage.setItem(this.emailKey, email);
  }

  getCustomerId(): number | null {
    const rawId = localStorage.getItem(this.customerIdKey);
    return rawId ? Number(rawId) : null;
  }

  setCustomerId(id: number): void {
    localStorage.setItem(this.customerIdKey, String(id));
  }

  getAuthToken(): string | null {
    return localStorage.getItem(this.authTokenKey);
  }

  setAuthToken(token: string): void {
    localStorage.setItem(this.authTokenKey, token);
  }

  clear(): void {
    localStorage.removeItem(this.emailKey);
    localStorage.removeItem(this.customerIdKey);
    localStorage.removeItem(this.authTokenKey);
  }
}
