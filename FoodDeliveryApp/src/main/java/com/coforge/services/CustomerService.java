package com.coforge.services;
 
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coforge.dtos.CustomerViewDto;
import com.coforge.entities.Customer;
import com.coforge.repository.CustomerRepository;
 
@Service
public class CustomerService implements CustomerServiceInterface {

    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public List<CustomerViewDto> getAllCustomers() {
        List<Customer> customers = customerRepository.findAll();
        return customers.stream()
                .map(c -> new CustomerViewDto(
                    c.getCustomerid(),
                    c.getFirstName(),
                    c.getLastName(),
                    c.getAge(),
                    c.getMobileNumber(),
                    c.getAddress()
                ))
                .toList();
    }

    @Override
    public Customer addCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    @Override
    public CustomerViewDto getCustomerById(long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + id));
        return new CustomerViewDto(
            customer.getCustomerid(),
            customer.getFirstName(),
            customer.getLastName(),
            customer.getAge(),
            customer.getMobileNumber(),
            customer.getAddress()
        );
    }

    @Override
    public Customer updateCustomer(Customer customer, long id) {
        Customer existing = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + id));
        existing.setFirstName(customer.getFirstName());
        existing.setLastName(customer.getLastName());
        existing.setAge(customer.getAge());
        existing.setMobileNumber(customer.getMobileNumber());
        existing.setEmail(customer.getEmail());
        existing.setAddress(customer.getAddress());
        return customerRepository.save(existing);
    }

    @Override
    public void deleteCustomer(long id) {
        if (!customerRepository.existsById(id)) {
            throw new RuntimeException("Customer not found with id: " + id);
        }
        customerRepository.deleteById(id);
    }

	@Override
	public Customer updateCustomerPasswordByEmail(String email, String newPwd) {
		// TODO Auto-generated method stub
		Customer c=customerRepository.findByEmail(email);
		if(c==null) {
			throw new RuntimeException("Customer not found");
		}
		c.setPassword(newPwd);
		customerRepository.save(c);
		return c;
	}
    
    
}
