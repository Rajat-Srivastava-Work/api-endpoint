package com.coforge.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coforge.dtos.OrderDTO;
import com.coforge.entities.Food;
import com.coforge.entities.FoodCart;
import com.coforge.entities.Item;
import com.coforge.entities.Order;
import com.coforge.entities.OrderStatus;
import com.coforge.repository.FoodCartRepository;
import com.coforge.repository.FoodRepository;
import com.coforge.repository.ItemRepository;
import com.coforge.repository.OrderRepository;

@Service
public class OrderService implements OrderServiceInterface {

    @Autowired
    private ItemRepository itemRepository;
	
	@Autowired
	private OrderRepository orderRepo;
	
	@Autowired
	private FoodRepository foodRepo;

	@Autowired
	private FoodCartRepository foodCartRepo;

	@Override
	public Order placeOrder(OrderDTO dto) {
		// Get customer's cart
		FoodCart cart = foodCartRepo.findByCustomer_Customerid(dto.getCustomerId())
				.orElseThrow(() -> new RuntimeException("No cart found for customer: " + dto.getCustomerId()));

		if (cart.getItemList().isEmpty()) {
			throw new RuntimeException("Cart is empty for customer: " + dto.getCustomerId());
		}

		Order order = new Order();

		// Convert cart items to Food entities
		List<Food> foods = cart.getItemList().stream()
				.map(item -> {
					Food food = new Food();
					food.setFoodName(item.getItemName());
					food.setPrice(item.getCost()); // Price comes from cart item cost
					Long restaurantId = null;
					if (item.getRestaurant() != null) {
						restaurantId = item.getRestaurant().getRestaurantId();
					} else {
						// fallback: find by item name if cart item lacks restaurant link
						Item original = itemRepository.findByItemNameContainingIgnoreCase(item.getItemName())
							.stream().findFirst().orElse(null);
						if (original != null && original.getRestaurant() != null) {
							restaurantId = original.getRestaurant().getRestaurantId();
						}
					}
					food.setRestaurantId(restaurantId != null ? restaurantId : 0L);
					return food;
				})
				.collect(Collectors.toList());

		// Save foods first to get IDs
		List<Food> savedFoods = foodRepo.saveAll(foods);

		// Calculate total from cart items
		double total = cart.getItemList().stream()
				.mapToDouble(item -> item.getCost() * item.getQuantity())
				.sum();

		order.setCustomerId(dto.getCustomerId());
		order.setFoods(savedFoods);
		order.setTotalAmount(total);
		order.setStatus(OrderStatus.PLACED);
		order.setOrderDate(java.time.LocalDateTime.now());

		// Clear the cart after placing order
		cart.getItemList().clear();
		foodCartRepo.save(cart);

		return orderRepo.save(order);
	}

	@Override
	public List<Order> getAllOrder() {
		return orderRepo.findAll();
	}

	@Override
	public List<Order> getOrdersByCustomerId(long customerId) {
		return orderRepo.findByCustomerIdOrderByOrderDateDesc(customerId);
	}

	@Override
	public List<Order> getOrdersByRestaurantId(long restaurantId) {
		return orderRepo.findDistinctByFoodsRestaurantIdOrderByOrderDateDesc(restaurantId);
	}

	@Override
	public Order getOrderById(long orderId) {
		return orderRepo.findById(orderId)
				.orElseThrow(() -> new RuntimeException("Order not found with id: " + orderId));
	}

	@Override
	public void deleteOrder(long orderId) {
		if (!orderRepo.existsById(orderId)) {
			throw new RuntimeException("Order not found with id: " + orderId);
		}
		orderRepo.deleteById(orderId);
	}

	@Override
	public Order updateOrderStatus(long orderId, String status) {
		Order order = orderRepo.findById(orderId)
				.orElseThrow(() -> new RuntimeException("Order not found with id: " + orderId));
		try {
			order.setStatus(OrderStatus.valueOf(status));
		} catch (IllegalArgumentException e) {
			throw new RuntimeException("Invalid status: " + status);
		}
		return orderRepo.save(order);
	}
}
