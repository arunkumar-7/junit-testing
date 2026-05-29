package com.stschool.junit.service;

import com.stschool.junit.exception.CustomerExistsException;
import com.stschool.junit.model.Customer;
import lombok.Builder;

import java.util.List;

public class CustomerService {

    List<Customer> customers;

    public CustomerService(List<Customer> customers) {
        this.customers = customers;
    }


    public Customer save(Customer customer) {
        customers.stream().filter(c -> c.getId() == customer.getId()).findAny().ifPresent(c -> {
            throw new CustomerExistsException("Customer with id " + customer.getId() + " already exists");
        });
        customers.add(customer);
        return customer;
    }
}
