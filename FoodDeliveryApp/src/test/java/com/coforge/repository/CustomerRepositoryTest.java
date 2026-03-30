package com.coforge.repository;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.coforge.entities.Caddress;
import com.coforge.entities.Customer;

@SpringBootTest
@Transactional
class CustomerRepositoryTest {

    @Autowired
    private CustomerRepository customerRepository;

    @Test
    void savingCustomerShouldAutoGenerateCustomerId() {
        Customer customer = new Customer();
        customer.setFirstName("Test");
        customer.setLastName("Customer");
        customer.setAge(25);
        customer.setMobileNumber("9876543210");
        customer.setEmail("customer" + System.nanoTime() + "@example.com");
        customer.setPassword("secret123");
        customer.setAddress(new Caddress("Sector 1", "Noida", "UP", "India", "201301"));

        Customer savedCustomer = customerRepository.saveAndFlush(customer);

        assertTrue(savedCustomer.getCustomerid() > 0, "Expected Hibernate/MySQL to generate the customer ID");
    }
}
