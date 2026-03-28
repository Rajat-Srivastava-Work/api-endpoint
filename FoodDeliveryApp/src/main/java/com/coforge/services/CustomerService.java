package com.coforge.services;
 
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coforge.dao.CustomerDao;
import com.coforge.entities.Customer;
 
@Service
public class CustomerService implements CustomerServiceInterface {

    @Autowired
    private CustomerDao customerDao;

    @Override
    public List<Customer> getAllCustomers() {
        return customerDao.getAllCustomer();
    }

    @Override
    public Customer addCustomer(Customer customer) {
        return customerDao.addCustomer(customer);
    }

    @Override
    public Customer getCustomerById(long id) {
        return customerDao.getCustomerById(id).orElse(null);
    }

    @Override
    public Customer updateCustomer(Customer customer, long id) {
        customer.setCustomerid(id);
        return customerDao.updateCustomer(customer);
    }

    @Override
    public void deleteCustomer(long id) {
        customerDao.deleteCustomer(id);
    }
}