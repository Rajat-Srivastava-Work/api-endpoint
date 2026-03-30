package com.coforge.services;

import java.util.List;

import com.coforge.dtos.OrderDTO;
import com.coforge.entities.Order;

public interface OrderServiceInterface {
	Order placeOrder(OrderDTO dto);
	List<Order> getAllOrder();
	List<Order> getOrdersByCustomerId(long customerId);
	List<Order> getOrdersByRestaurantId(long restaurantId);
	Order getOrderById(long orderId);
	void deleteOrder(long orderId);
	Order updateOrderStatus(long orderId,String status);

}
