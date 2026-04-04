import { Food } from './food.model';

export enum OrderStatus {
  PLACED = 'PLACED',
  PENDING = 'PENDING',
  CONFIRMED = 'CONFIRMED',
  DELIVERED = 'DELIVERED',
  CANCELLED = 'CANCELLED'
}

export interface Order {
  orderId: number;
  customerId: number;
  totalAmount: number;
  foods: Food[];
  status: OrderStatus;
  orderDate: string;
}