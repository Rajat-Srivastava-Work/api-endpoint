package com.coforge.services;

import java.util.List;

import com.coforge.dtos.CustomerViewDto;
import com.coforge.entities.Customer;

public interface CustomerServiceInterface {
	public List<CustomerViewDto> getAllCustomers();
	  public Customer addCustomer(Customer customer);
	  public CustomerViewDto getCustomerById(long id);
	  public Customer updateCustomer(Customer customer, long id);
	  public void deleteCustomer(long id);
	  public Customer updateCustomerPasswordByEmail(String email, String newPwd);
}
