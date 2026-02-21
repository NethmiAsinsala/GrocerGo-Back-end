package edu.icet.service;


import edu.icet.model.Customer;

import java.util.List;

public interface CustomerService {
    boolean addCustomer(Customer customer);

//    void updateCustomer(CustomerDto dto);
//
 boolean deleteCustomer(String id);
//
//    CustomerDto searchCustomer(Integer id);

    List<Customer> getAll();
}
