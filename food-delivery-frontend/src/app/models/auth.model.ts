export interface LoginDTO {
  email: string;
  password: string;
}

export interface ForgetPasswordRequest {
  email: string;
  newPassword: string;
}

export interface AuthResponse {
  token: string;
  email: string;
  customerId?: number;
}

export interface OtpRequest {
  email: string;
}

export interface OtpResponse {
  otp: string;
  message: string;
}