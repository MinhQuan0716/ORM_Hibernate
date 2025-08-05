package com.likelion.ktc.orm.repository.impl;
import java.util.List;
import java.util.Optional;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Repository;

import com.likelion.ktc.orm.model.Customer;
import com.likelion.ktc.orm.repository.CustomerRepository;
import com.likelion.ktc.orm.utility.HibernateUtility;
@Repository
public class CustomerRepositoryImpl implements CustomerRepository {

     @Override
     public void insert(Customer entity) {
        // TODO Auto-generated method stub
         Transaction transaction=null;
        try(Session session =HibernateUtility.getSessionFactory().openSession()){
              transaction=session.beginTransaction();
               session.persist(entity);
              transaction.commit();
        } catch(Exception ex){
          if(Optional.ofNullable(transaction).isPresent()) transaction.rollback();
          ex.printStackTrace();
        }
     }
     @Override
     public List<Customer> selectAll() {
        // TODO Auto-generated method stub
 
        try (Session session=HibernateUtility.getSessionFactory().openSession()) {
            String hql="FROM Customer";
           return  session.createQuery(hql,Customer.class).list();
        } 
     }
     @Override
     public void update(Customer customer) {
      Transaction transaction = null;
    try (Session session = HibernateUtility.getSessionFactory().openSession()) {
        transaction = session.beginTransaction();
        session.merge(customer); 
        transaction.commit();
    } catch (Exception e) {
        if (transaction != null) transaction.rollback();
        e.printStackTrace(); // Consider proper logging
    }
     }
     @Override
     public void delete(Long id) {
        Transaction transaction = null;
    try (Session session = HibernateUtility.getSessionFactory().openSession()) {
        transaction = session.beginTransaction();

        Customer customer = selectById(id);
        if (customer != null) {
            session.remove(customer);
        } else {
            System.out.println("Customer with ID " + id + " not found.");
        }

        transaction.commit();
    } catch (Exception e) {
        if (transaction != null) transaction.rollback();
        e.printStackTrace(); // Consider proper logging, of course
    }
     }
     @Override
     public Customer selectById(Long id) {
        // TODO Auto-generated method stub
            Customer findCustomer=new Customer();
          try (Session session=HibernateUtility.getSessionFactory().openSession()) {
            findCustomer= session.get(Customer.class,id);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return findCustomer;
     }
     @Override
     public Customer selectByEmail(String email) {
        // TODO Auto-generated method stub
        Customer findCustomer=new Customer();
          try (Session session=HibernateUtility.getSessionFactory().openSession()) {
            String hql="From Customer c where c.email=:email";
            findCustomer= session.createQuery(hql,Customer.class)
                                 .setParameter("email", email)
                                 .uniqueResult();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return findCustomer;
     }
    }
