package com.edutech.progressive.service.impl;

import java.sql.SQLException;
import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.edutech.progressive.entity.Accounts;
import com.edutech.progressive.entity.Customers;
import com.edutech.progressive.entity.Transactions;

import com.edutech.progressive.repository.AccountRepository;
import com.edutech.progressive.repository.CustomerRepository;
import com.edutech.progressive.repository.TransactionRepository;

import com.edutech.progressive.service.CustomerService;

@Service
public class CustomerServiceImplJpa implements CustomerService {

    private final CustomerRepository customerRepository;
    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public CustomerServiceImplJpa(
            CustomerRepository customerRepository,
            AccountRepository accountRepository,
            TransactionRepository transactionRepository) {

        this.customerRepository = customerRepository;
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    @Override
    public List<Customers> getAllCustomers()
            throws SQLException {

        return customerRepository.findAll();
    }

    @Override
    public Customers getCustomerById(int customerId)
            throws SQLException {

        return customerRepository.findByCustomerId(customerId);
    }

    private void validateRole(String role) {

        if (role == null ||
                (!role.equals("USER") &&
                 !role.equals("ADMIN"))) {

            throw new IllegalArgumentException(
                "Role must be USER or ADMIN"
            );
        }
    }

    @Override
    public int addCustomer(Customers customers)
            throws SQLException {

        validateRole(customers.getRole());

        Customers existing =
            customerRepository.findByEmail(
                customers.getEmail()
            );

        if (existing != null) {
            throw new IllegalArgumentException(
                "Email already exists"
            );
        }

        Customers saved = customerRepository.save(customers);

        return saved.getCustomerId();
    }

    @Override
    public void updateCustomer(Customers customers)
            throws SQLException {

        validateRole(customers.getRole());

        Customers existing =
            customerRepository.findByEmail(
                customers.getEmail()
            );

        if (existing != null &&
                existing.getCustomerId() != customers.getCustomerId()) {

            throw new IllegalArgumentException(
                "Email already exists"
            );
        }

        customerRepository.save(customers);
    }

    @Override
    @Transactional
    public void deleteCustomer(int customerId)
            throws SQLException {

        Customers customer =
            customerRepository.findByCustomerId(customerId);

        if (customer == null) {
            throw new IllegalArgumentException(
                "Customer not found"
            );
        }

        List<Accounts> accounts = accountRepository.findAll();

        for (Accounts account : accounts) {

            if (account.getCustomerId() == customerId) {

                List<Transactions> transactions =
                    transactionRepository.findAll();

                for (Transactions transaction : transactions) {

                    if (transaction.getAccountId() ==
                            account.getAccountId()) {

                        transactionRepository.delete(transaction);
                    }
                }

                accountRepository.delete(account);
            }
        }

        customerRepository.delete(customer);
    }

    @Override
    public List<Customers> getAllCustomersSortedByName()
            throws SQLException {

        return customerRepository.findAll(
            Sort.by(Sort.Direction.ASC, "name")
        );
    }
}