package com.edutech.progressive.service;

import java.util.List;
import java.util.Optional;

import org.springframework.context.annotation.Primary;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.edutech.progressive.entity.Customers;
import com.edutech.progressive.repository.CustomerRepository;

@Service
@Primary
public class CustomerLoginService implements UserDetailsService {

    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;

    public CustomerLoginService(
            CustomerRepository customerRepository,
            PasswordEncoder passwordEncoder) {

        this.customerRepository = customerRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<Customers> getAllUsers() {
        return customerRepository.findAll();
    }

    public Optional<Customers> getUserById(Integer userId) {
        return customerRepository.findById(userId);
    }

    public Customers getUserByName(String username) {
        return customerRepository.findByUsername(username);
    }

    public Customers createUser(Customers user) {

        if (user.getUsername() == null ||
                user.getUsername().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Username is required");
        }

        if (customerRepository.findByUsername(
                user.getUsername()) != null) {

            throw new IllegalArgumentException(
                    "Username already exists");
        }

        if (customerRepository.findByEmail(
                user.getEmail()) != null) {

            throw new IllegalArgumentException(
                    "Email already exists");
        }

        validateRole(user.getRole());

        user.setPassword(
                passwordEncoder.encode(user.getPassword())
        );

        return customerRepository.save(user);
    }

    public Customers updateUser(Customers user) {

        Customers existing = customerRepository.findById(
                user.getCustomerId()
        ).orElseThrow(() ->
                new IllegalArgumentException("Customer not found")
        );

        validateRole(user.getRole());

        Customers sameUsername =
                customerRepository.findByUsername(user.getUsername());

        if (sameUsername != null &&
                sameUsername.getCustomerId() != user.getCustomerId()) {
            throw new IllegalArgumentException(
                    "Username already exists");
        }

        Customers sameEmail =
                customerRepository.findByEmail(user.getEmail());

        if (sameEmail != null &&
                sameEmail.getCustomerId() != user.getCustomerId()) {
            throw new IllegalArgumentException(
                    "Email already exists");
        }

        existing.setName(user.getName());
        existing.setEmail(user.getEmail());
        existing.setUsername(user.getUsername());
        existing.setRole(user.getRole());

        if (user.getPassword() != null &&
                !user.getPassword().isEmpty() &&
                !user.getPassword().equals(existing.getPassword())) {

            existing.setPassword(
                    passwordEncoder.encode(user.getPassword())
            );
        }

        return customerRepository.save(existing);
    }

    public void deleteUser(Integer id) {
        customerRepository.deleteById(id);
    }

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        Customers customer =
                customerRepository.findByUsername(username);

        if (customer == null) {
            throw new UsernameNotFoundException(
                    "User not found: " + username);
        }

        return User.withUsername(customer.getUsername())
                .password(customer.getPassword())
                .authorities(customer.getRole())
                .build();
    }

    private void validateRole(String role) {
        if (!"USER".equals(role) && !"ADMIN".equals(role)) {
            throw new IllegalArgumentException(
                    "Role must be USER or ADMIN");
        }
    }
}