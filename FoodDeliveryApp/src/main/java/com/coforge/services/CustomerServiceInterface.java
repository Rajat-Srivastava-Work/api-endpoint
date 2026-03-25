package com.coforge.services;

import java.util.List;

import com.coforge.entities.Customer;

public interface CustomerServiceInterface {
	public List<Customer> getAllCustomers();
	  public Customer addCustomer(Customer customer);
	  public Customer getCustomerById(long id);
	  public Customer updateCustomer(Customer customer, long id);
	  public void deleteCustomer(long id);
}
