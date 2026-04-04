export interface Bill {
  billId: number;
  orderId: number;
  customerId: number;
  totalAmount: number;
  tax: number;
  finalAmount: number;
  paymentMethod: string;
  paymentStatus: string;
}

export interface BillPaymentRequest {
  paymentMethod: 'CASH_ON_DELIVERY' | 'ONLINE' | 'UPI';
}