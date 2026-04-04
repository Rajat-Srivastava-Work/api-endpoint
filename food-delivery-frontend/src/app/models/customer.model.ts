import { Caddress } from './address.model';

export interface Customer {
  customerid: number;
  firstName: string;
  lastName: string;
  age: number;
  mobileNumber: string;
  address: Caddress;
  email: string;
  password?: string;
}

export interface CustomerViewDto {
  customerId: number;
  firstName: string;
  lastName: string;
  age: number;
  mobileNumber: string;
  address: Caddress;
}