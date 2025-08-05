package com.likelion.ktc.orm.mapper.impl;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import com.likelion.ktc.orm.dto.CustomerDTO;
import com.likelion.ktc.orm.mapper.CustomerMapper;
import com.likelion.ktc.orm.model.Customer;


@Component
public class CustomerMapperImpl implements CustomerMapper{

    @Override
    public CustomerDTO toDTO(Customer entity) {
        // TODO Auto-generated method stub
       CustomerDTO dto=new CustomerDTO();
       BeanUtils.copyProperties(entity, dto);
       return dto;
    }

    @Override
    public Customer toEntity(CustomerDTO dto) {
        // TODO Auto-generated method stub
        Customer customer =new Customer();
        BeanUtils.copyProperties(dto, customer);
        return customer;
    }

    
}