package com.coforge.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.coforge.dtos.OrderDTO;
import com.coforge.entities.Order;
import com.coforge.services.OrderServiceInterface;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin
public class OrderController {
	
	@Autowired
	private OrderServiceInterface service;
	
	@PostMapping
	public Order placeOrder(@RequestBody OrderDTO dto) {
		return service.placeOrder(dto);
	}
	
	@GetMapping
	public List<Order> getAllOrders(){
		return service.getAllOrder();
	}

	@GetMapping("/customer/{customerId}")
	public List<Order> getOrdersByCustomerId(@PathVariable long customerId) {
		return service.getOrdersByCustomerId(customerId);
	}

	@GetMapping("/restaurant/{restaurantId}")
	public List<Order> getOrdersByRestaurantId(@PathVariable long restaurantId) {
		return service.getOrdersByRestaurantId(restaurantId);
	}
	
	@GetMapping("/{id}")
	public Order getOrder(@PathVariable("id") long id) {
		return service.getOrderById(id);
	}
	
	@DeleteMapping("/{id}")
	public String deleteOrder(@PathVariable("id") long id) {
		service.deleteOrder(id);
		return "Order deleted";
	}
	
	@PutMapping("/{orderId}/status")
	public Order updateStatus(@PathVariable("orderId") long orderId, @RequestParam String status) {
		return service.updateOrderStatus(orderId, status);
	}
}