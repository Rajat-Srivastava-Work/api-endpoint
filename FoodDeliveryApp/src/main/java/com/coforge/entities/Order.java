package com.coforge.entities;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "orders")
public class Order {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long orderId;
	private long customerId;
	private double totalAmount;
	@ManyToMany
	private List<Food> foods;
	@Enumerated(EnumType.STRING)
	private OrderStatus status;
	private LocalDateTime orderDate;
	public Order(long customerId, double totalAmount, List<Food> foods, OrderStatus status, LocalDateTime orderDate) {
		super();
		this.customerId = customerId;
		this.totalAmount = totalAmount;
		this.foods = foods;
		this.status = status;
		this.orderDate = orderDate;
	}
	

}
