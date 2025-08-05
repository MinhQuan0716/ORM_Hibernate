package com.likelion.ktc.orm.mapper;

import com.likelion.ktc.orm.dto.CustomerDTO;
import com.likelion.ktc.orm.model.Customer;

public interface CustomerMapper {
   CustomerDTO toDTO(Customer entity);
    Customer toEntity(CustomerDTO dto);
} 