package com.coforge.services;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coforge.dtos.OrderDTO;
import com.coforge.entities.Food;
import com.coforge.entities.Order;
import com.coforge.entities.OrderStatus;
import com.coforge.repository.FoodRepository;
import com.coforge.repository.OrderRepository;
@Service
public class OrderService implements OrderServiceInterface {
	
	@Autowired
	private OrderRepository orderRepo;
	
	@Autowired
	private FoodRepository foodRepo;

	@Override
	public Order placeOrder(OrderDTO dto) {
		// TODO Auto-generated method stub
		
		Order order=new Order();
		
		List<Food> foods=foodRepo.findAllById(dto.getFoodIds());
		
		double total=foods.stream().mapToDouble(Food::getPrice).sum();
		order.setCustomerId(dto.getCustomerId());
		order.setFoods(foods);
		order.setTotalAmount(total);
		order.setStatus(OrderStatus.PLACED);
		return orderRepo.save(order);
	}

	@Override
	public List<Order> getAllOrder() {
		// TODO Auto-generated method stub
		return orderRepo.findAll();
	}

	@Override
	public Order getOrderById(long orderId) {
		// TODO Auto-generated method stub
		return orderRepo.findById(orderId).orElseThrow(()->new RuntimeException("Order not found"));
	}

	@Override
	public void deleteOrder(long orderId) {
		// TODO Auto-generated method stub
		orderRepo.deleteById(orderId);
		
	}

	@Override
	public Order updateOrderStatus(long orderId, String status) {
		// TODO Auto-generated method stub
		Order order=orderRepo.findById(orderId)
				.orElseThrow(()->new RuntimeException("Order not found"));
		order.setStatus(OrderStatus.valueOf(status));
		return orderRepo.save(order);
	}

}
