package com.edutech.progressive.service.impl;

import java.sql.SQLException;
import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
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
    private final PasswordEncoder passwordEncoder;

    public CustomerServiceImplJpa(
            CustomerRepository customerRepository,
            AccountRepository accountRepository,
            TransactionRepository transactionRepository,
            PasswordEncoder passwordEncoder) {

        this.customerRepository = customerRepository;
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
        this.passwordEncoder = passwordEncoder;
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

        if (!"USER".equals(role) &&
                !"ADMIN".equals(role)) {

            throw new IllegalArgumentException(
                    "Role must be USER or ADMIN");
        }
    }

    @Override
    public int addCustomer(Customers customers)
            throws SQLException {

        validateRole(customers.getRole());

        if (customerRepository.findByEmail(
                customers.getEmail()) != null) {

            throw new IllegalArgumentException(
                    "Email already exists");
        }

        if (customerRepository.findByUsername(
                customers.getUsername()) != null) {

            throw new IllegalArgumentException(
                    "Username already exists");
        }

        customers.setPassword(
                passwordEncoder.encode(customers.getPassword())
        );

        Customers saved = customerRepository.save(customers);

        return saved.getCustomerId();
    }

    @Override
    public void updateCustomer(Customers customers)
            throws SQLException {

        validateRole(customers.getRole());

        Customers existing = customerRepository.findById(
                customers.getCustomerId()
        ).orElseThrow(() ->
                new IllegalArgumentException("Customer not found")
        );

        Customers sameEmail =
                customerRepository.findByEmail(customers.getEmail());

        if (sameEmail != null &&
                sameEmail.getCustomerId() != customers.getCustomerId()) {

            throw new IllegalArgumentException(
                    "Email already exists");
        }

        Customers sameUsername =
                customerRepository.findByUsername(customers.getUsername());

        if (sameUsername != null &&
                sameUsername.getCustomerId() != customers.getCustomerId()) {

            throw new IllegalArgumentException(
                    "Username already exists");
        }

        existing.setName(customers.getName());
        existing.setEmail(customers.getEmail());
        existing.setUsername(customers.getUsername());
        existing.setRole(customers.getRole());

        String newPassword = customers.getPassword();

        if (newPassword != null &&
                !newPassword.isEmpty() &&
                !newPassword.equals(existing.getPassword())) {

            existing.setPassword(
                    passwordEncoder.encode(newPassword)
            );
        }

        customerRepository.save(existing);
    }

    @Override
    @Transactional
    public void deleteCustomer(int customerId)
            throws SQLException {

        Customers customer =
                customerRepository.findByCustomerId(customerId);

        if (customer == null) {
            throw new IllegalArgumentException(
                    "Customer not found");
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