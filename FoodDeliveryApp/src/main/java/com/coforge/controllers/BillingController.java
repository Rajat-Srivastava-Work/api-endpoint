package com.coforge.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.coforge.dtos.BillPaymentRequest;
import com.coforge.entities.Bill;
import com.coforge.services.BillingService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/bills")
@CrossOrigin
public class BillingController {

	@Autowired
	private BillingService service;

	@PostMapping("/{orderId}")
	public Bill generateBill(@PathVariable("orderId") Long orderId) {
		return service.generateBill(orderId);
	}

	@GetMapping("/order/{orderId}")
	public Bill getBillByOrder(@PathVariable long orderId) {
		return service.getBillByOrder(orderId);
	}

	@GetMapping("/customer/{customerId}")
	public List<Bill> getBillByCustomer(@PathVariable long customerId) {
		return service.getBillByCustomer(customerId);
	}

	@GetMapping("/payment-options")
	public List<String> getPaymentOptions() {
		return service.getPaymentOptions();
	}

	@PutMapping("/{billId}/pay")
	public Bill payBill(@PathVariable long billId, @Valid @RequestBody BillPaymentRequest request) {
		return service.payBill(billId, request.getPaymentMethod());
	}

	@PutMapping("/{billId}/status")
	public Bill updatePaymentStatus(@PathVariable long billId, @RequestParam String status) {
		return service.updatePaymentStatus(billId, status);
	}
}
