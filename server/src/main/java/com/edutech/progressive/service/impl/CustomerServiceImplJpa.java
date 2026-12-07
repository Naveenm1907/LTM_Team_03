package com.edutech.progressive.service.impl;

import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;

import com.edutech.progressive.entity.Customers;
import com.edutech.progressive.repository.CustomerRepository;

@Service
public class CustomerServiceImplJpa {

    @Autowired
    private CustomerRepository customerRepository;

    public List<Customers> getAllCustomers()
            throws SQLException {

        return customerRepository.findAll();
    }

    public int addCustomer(@NonNull Customers customers)
            throws SQLException {

        Customers saved = customerRepository.save(customers);

        return saved.getCustomerId();
    }

    public List<Customers> getAllCustomersSortedByName()
            throws SQLException {

        return customerRepository.findAll(
                Sort.by(Sort.Direction.ASC, "name")
        );
    }

    public void updateCustomer(@NonNull Customers customers)
            throws SQLException {

        customerRepository.save(customers);
    }

    public void deleteCustomer(int customerId)
            throws SQLException {

        customerRepository.deleteById(customerId);
    }

    public Customers getCustomerById(int customerId)
            throws SQLException {

        return customerRepository.findById(customerId)
                .orElse(null);
    }
}