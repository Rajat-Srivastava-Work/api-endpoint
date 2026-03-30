package com.coforge.services;

import java.util.List;

import com.coforge.entities.Bill;

public interface BillingServiceInterface {
	Bill generateBill(long orderId);
	Bill getBillByOrder(long orderId);
	List<Bill> getBillByCustomer(long customerId);
	List<String> getPaymentOptions();
	Bill payBill(long billId, String paymentMethod);
	Bill updatePaymentStatus(long billId,String status);

}
