package com.coforge.services;

import java.util.List;
import java.util.Locale;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coforge.entities.Bill;
import com.coforge.entities.Order;
import com.coforge.repository.BillRepository;
import com.coforge.repository.OrderRepository;

@Service
public class BillingService implements BillingServiceInterface {

	private static final List<String> SUPPORTED_PAYMENT_METHODS = List.of("CASH_ON_DELIVERY", "ONLINE", "UPI");

	@Autowired
	private BillRepository billRepo;

	@Autowired
	private OrderRepository orderRepo;

	@Override
	public Bill generateBill(long orderId) {
		Order order = orderRepo.findById(orderId)
				.orElseThrow(() -> new RuntimeException("Order not found with id: " + orderId));

		Bill bill = new Bill();
		double total = order.getTotalAmount();
		double tax = total * 0.10;
		double finalAmount = total + tax;

		bill.setOrderId(order.getOrderId());
		bill.setCustomerId(order.getCustomerId());
		bill.setTotalAmount(total);
		bill.setTax(tax);
		bill.setFinalAmount(finalAmount);
		bill.setPaymentMethod(null);
		bill.setPaymentStatus("PENDING");

		return billRepo.save(bill);
	}

	@Override
	public Bill getBillByOrder(long orderId) {
		Bill bill = billRepo.findByOrderId(orderId);
		if (bill == null) {
			throw new RuntimeException("Bill not found for order id: " + orderId);
		}
		return bill;
	}

	@Override
	public List<Bill> getBillByCustomer(long customerId) {
		List<Bill> bills = billRepo.findByCustomerId(customerId);
		if (bills.isEmpty()) {
			throw new RuntimeException("No bills found for customer id: " + customerId);
		}
		return bills;
	}

	@Override
	public List<String> getPaymentOptions() {
		return SUPPORTED_PAYMENT_METHODS;
	}

	@Override
	public Bill payBill(long billId, String paymentMethod) {
		Bill bill = billRepo.findById(billId)
				.orElseThrow(() -> new RuntimeException("Bill not found with id: " + billId));

		bill.setPaymentMethod(normalizePaymentMethod(paymentMethod));
		bill.setPaymentStatus("PAID");
		return billRepo.save(bill);
	}

	@Override
	public Bill updatePaymentStatus(long billId, String status) {
		Bill bill = billRepo.findById(billId)
				.orElseThrow(() -> new RuntimeException("Bill not found with id: " + billId));
		bill.setPaymentStatus(status);
		return billRepo.save(bill);
	}

	private String normalizePaymentMethod(String paymentMethod) {
		if (paymentMethod == null || paymentMethod.isBlank()) {
			throw new IllegalArgumentException("Payment method is required.");
		}

		String normalized = paymentMethod.trim()
				.toUpperCase(Locale.ROOT)
				.replace("-", "_")
				.replace(" ", "_");

		if ("COD".equals(normalized)) {
			normalized = "CASH_ON_DELIVERY";
		}

		if (!SUPPORTED_PAYMENT_METHODS.contains(normalized)) {
			throw new IllegalArgumentException("Invalid payment method. Choose CASH_ON_DELIVERY, ONLINE, or UPI.");
		}

		return normalized;
	}
}
