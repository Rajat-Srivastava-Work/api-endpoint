export interface LoginDTO {
  email: string;
  password: string;
}

export interface AuthResponse {
  token: string;
  user: any; // Could be Customer or Restaurant
  role: string;
}