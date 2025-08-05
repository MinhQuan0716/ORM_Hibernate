package com.likelion.ktc.orm.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.likelion.ktc.orm.dto.CustomerDTO;
import com.likelion.ktc.orm.mapper.CustomerMapper;
import com.likelion.ktc.orm.model.Customer;
import com.likelion.ktc.orm.service.CustomerService;

import com.likelion.ktc.orm.repository.CustomerRepository;
@Service
public class CustomerServiceImpl implements CustomerService{
    @Autowired
     private CustomerRepository customerRepository;
     @Autowired
     private CustomerMapper customerMapper;
    @Override
    public void CreateCustomer(CustomerDTO dto) {
        // TODO Auto-generated method stub
        Customer customer=customerMapper.toEntity(dto);
        customerRepository.insert(customer);
    }

    @Override
    public CustomerDTO getCustomer(Long id) {
        // TODO Auto-generated method stub
       Customer customer=customerRepository.selectById(id);
       CustomerDTO dto=customerMapper.toDTO(customer);
       return dto;
    }

    @Override
    public List<CustomerDTO> customerList() {
        // TODO Auto-generated method stub
        List<Customer> listCust=customerRepository.selectAll();
        List<CustomerDTO> listCustomer=new ArrayList<CustomerDTO>();
        for (Customer customer : listCust) {
            CustomerDTO dto=customerMapper.toDTO(customer);
            listCustomer.add(dto);
        }
        return listCustomer;
    }

    @Override
    public void UpdateCustomer(CustomerDTO dto, Long Id) {
        Customer customer=customerRepository.selectById(Id);
        if(customer==null){
            throw new IllegalArgumentException("User do not exist");
        }
        // Rember to not add id in the request body
        Customer updateCustomer=customerMapper.toEntity(dto);
        updateCustomer.setId(Id);// add this to prevent java.lang.IllegalStateException: org.hibernate.resource.jdbc.internal.LogicalConnectionManagedImpl@66f1b0ba is closed error
        customerRepository.update(updateCustomer);

    }

    @Override
    public void deleteCustomer(Long id) {
        customerRepository.delete(id);
    }

    @Override
    public CustomerDTO getCustomerById(Long id) {
       Customer custDetail=customerRepository.selectById(id);
       CustomerDTO dto=customerMapper.toDTO(custDetail);
        return dto;
    }

    @Override
    public CustomerDTO getCustomerByEmail(String email) {
        // TODO Auto-generated method stub
       Customer custDetail=customerRepository.selectByEmail(email);
       CustomerDTO dto=customerMapper.toDTO(custDetail);
        return dto;
    }
    
}
