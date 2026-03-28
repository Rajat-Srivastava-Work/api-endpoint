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
		// TODO Auto-generated method stub
		Order order=orderRepo.findById(orderId)
				.orElseThrow(()-> new RuntimeException("Order not found"));
		Bill bill=new Bill();
		double total=order.getTotalAmount();
		double tax=total*0.10;
		double finalAmount=total+tax;
		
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
		// TODO Auto-generated method stub
		return billRepo.findByOrderId(orderId);
	}

	@Override
	public List<Bill> getBillByCustomer(long customerId) {
		// TODO Auto-generated method stub
		return billRepo.findByCustomerId(customerId);
	}

	@Override
	public Bill updatePaymentStatus(long billId, String status) {
		// TODO Auto-generated method stub
		Bill bill=billRepo.findById(billId)
				.orElseThrow(()->new RuntimeException("Bill not found"));
		bill.setPaymentStatus(status);
		return billRepo.save(bill);
	}
	
	

}
