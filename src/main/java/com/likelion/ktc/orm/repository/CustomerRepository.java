package com.likelion.ktc.orm.repository;
import com.likelion.ktc.orm.model.*;
import java.util.*;
public interface CustomerRepository {
    void insert (Customer entity);
     Customer selectById(Long id);
     Customer selectByEmail (String email);
     List<Customer> selectAll();
     void update(Customer customer);
     void delete(Long id);
}
