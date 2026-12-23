package com.edutech.progressive.controller;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.web.bind.annotation.*;

import com.edutech.progressive.entity.Customers;
import com.edutech.progressive.entity.Transactions;
import com.edutech.progressive.service.impl.CustomerServiceImplArraylist;
import com.edutech.progressive.service.impl.CustomerServiceImplJpa; 

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    @Autowired
    private CustomerServiceImplJpa customerService;

    @Autowired
    private CustomerServiceImplArraylist arrayListService;

    @GetMapping
    public List<Customers> getAllCustomers() throws Exception {
        return customerService.getAllCustomers();
    }

    @GetMapping("/{customerId}")
    public Customers getCustomerById( @PathVariable int customerId) throws Exception {

        return customerService.getCustomerById(customerId);
    }

    @GetMapping("/fromArrayList")
    public List<Customers> getAllCustomersFromArrayList()
            throws Exception {

        return arrayListService.getAllCustomers();   
    }

    @GetMapping("/fromArrayList/all")
    public List<Customers> getAllCustomersSortedByNameFromArrayList()
            throws Exception {

        return arrayListService.getAllCustomersSortedByName();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public int addCustomer(@RequestBody @NonNull Customers customers)
            throws Exception {

        return customerService.addCustomer(customers);
    }

    @PostMapping("/toArrayList")
    @ResponseStatus(HttpStatus.CREATED)
    public int addCustomersToArrayList(@RequestBody Customers customers)throws SQLException {
        return arrayListService.addCustomer(customers);
}

    @PutMapping("/{customerId}")
    public void updateCustomer(
            @PathVariable int customerId,
            @RequestBody Customers customers) throws Exception {

        customers.setCustomerId(customerId);
        customerService.updateCustomer(customers);
    }

    @DeleteMapping("/{customerId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCustomer(
            @PathVariable int customerId) throws Exception {

        customerService.deleteCustomer(customerId);
    }
}