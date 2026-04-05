import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { LoginDTO, AuthResponse } from '../models/auth.model';

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  private apiUrl = 'http://localhost:8080/auth';

  constructor(private http: HttpClient) { }

  loginCustomer(loginDto: LoginDTO): Observable<AuthResponse> {
    return this.http.post<AuthResponse>(`${this.apiUrl}/login/customer`, loginDto);
  }

  loginAdmin(loginDto: LoginDTO): Observable<any> {
    return this.http.post<any>(`${this.apiUrl}/login/admin`, loginDto);
  }

  registerCustomer(customer: any): Observable<any> {
    return this.http.post<any>(`${this.apiUrl}/register/customer`, customer);
  }
}