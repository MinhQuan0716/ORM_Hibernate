package com.likelion.ktc.orm.service;
import java.util.List;

import com.likelion.ktc.orm.dto.*;
import com.likelion.ktc.orm.model.Customer;
public interface CustomerService {
    void CreateCustomer(CustomerDTO dto);
    CustomerDTO getCustomer(Long id);
    List<CustomerDTO> customerList();
    void UpdateCustomer(CustomerDTO dto,Long Id);
    void deleteCustomer(Long id);
    CustomerDTO getCustomerById(Long id);
    CustomerDTO getCustomerByEmail(String email);
}
