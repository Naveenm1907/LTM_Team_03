package com.edutech.progressive.service;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.edutech.progressive.entity.Customers;
import com.edutech.progressive.repository.CustomerRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final CustomerRepository customerRepository;

    public CustomUserDetailsService(
            CustomerRepository customerRepository) {

        this.customerRepository = customerRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        Customers customer =
                customerRepository.findByUsername(username);

        if (customer == null) {
            throw new UsernameNotFoundException(
                    "Customer not found: " + username);
        }

        return User.withUsername(customer.getUsername())
                .password(customer.getPassword())
                .roles(customer.getRole())
                .build();
    }
}