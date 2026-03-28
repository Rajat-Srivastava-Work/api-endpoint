package com.coforge.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.coforge.entities.Bill;

public interface BillRepository extends JpaRepository<Bill, Long> {
	List<Bill> findByCustomerId(long customerId);
	Bill findByOrderId(long orderId);

}
