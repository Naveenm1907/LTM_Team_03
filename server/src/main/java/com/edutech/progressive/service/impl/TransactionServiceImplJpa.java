package com.edutech.progressive.service.impl;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.edutech.progressive.entity.Accounts;
import com.edutech.progressive.entity.Transactions;
import com.edutech.progressive.repository.AccountRepository;
import com.edutech.progressive.repository.TransactionRepository;

@Service
public class TransactionServiceImplJpa {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private AccountRepository accountRepository;

    public List<Transactions> getAllTransactions() throws SQLException {
        return transactionRepository.findAll();
    }

    public Transactions getTransactionById(int transactionId) throws SQLException {
        return transactionRepository.findById(transactionId).orElse(null);
    }

    public int addTransaction(Transactions transaction) throws SQLException {
        Transactions saved = transactionRepository.save(transaction);
        return saved.getTransactionId();
    }

    public void updateTransaction(Transactions transaction) throws SQLException {
        transactionRepository.save(transaction);
    }

    public void deleteTransaction(int transactionId) throws SQLException {
        transactionRepository.deleteById(transactionId);
    }

    public List<Transactions> getTransactionsByCustomerId(int customerId) throws SQLException {
        // Step 1: collect the account IDs that belong to this customer
        List<Integer> accountIds = new ArrayList<>();
        for (Accounts a : accountRepository.findAll()) {
            if (a.getCustomerId() == customerId) {
                accountIds.add(a.getAccountId());
            }
        }

        // Step 2: keep only the transactions made on those accounts
        List<Transactions> result = new ArrayList<>();
        for (Transactions t : transactionRepository.findAll()) {
            if (accountIds.contains(t.getAccountId())) {
                result.add(t);
            }
        }
        return result;
    }
}