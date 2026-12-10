package com.edutech.progressive.service.impl;
import com.edutech.progressive.entity.*;
import java.util.List;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.sql.*;
@Service 
public class CustomerServiceImplArraylist {
    private static List<Customers> customersList= new ArrayList<>();
    public List<Customers> getAllCustomers() throws SQLException{
        return customersList;
    }
    public int addCustomer(Customers customers) throws SQLException{
        customersList.add(customers);
        return customersList.size();
    }
    public List<Customers> getAllCustomersSortedByName() throws SQLException{
        Collections.sort(customersList);
        return customersList;
    }
    public void emptyArrayList(){
        customersList.clear();;
    }
}