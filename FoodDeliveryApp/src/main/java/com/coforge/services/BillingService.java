package com.coforge.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coforge.entities.Bill;
import com.coforge.entities.Order;
import com.coforge.repository.BillRepository;
import com.coforge.repository.OrderRepository;

@Service
public class BillingService implements BillingServiceInterface {
	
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
	public Bill updatePaymentStatus(long billId, String status) {
		Bill bill = billRepo.findById(billId)
				.orElseThrow(() -> new RuntimeException("Bill not found with id: " + billId));
		bill.setPaymentStatus(status);
		return billRepo.save(bill);
	}
}
