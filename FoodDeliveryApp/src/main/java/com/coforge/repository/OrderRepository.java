package com.coforge.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.coforge.entities.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

	List<Order> findByCustomerIdOrderByOrderDateDesc(long customerId);

	List<Order> findDistinctByFoodsRestaurantIdOrderByOrderDateDesc(long restaurantId);
}
