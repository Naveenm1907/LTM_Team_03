package com.edutech.progressive.service.impl;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.edutech.progressive.entity.Accounts;
import com.edutech.progressive.entity.Transactions;
import com.edutech.progressive.repository.AccountRepository;
import com.edutech.progressive.repository.TransactionRepository;
import com.edutech.progressive.service.TransactionService;

@Service
public class TransactionServiceImplJpa implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;

    public TransactionServiceImplJpa(
            TransactionRepository transactionRepository,
            AccountRepository accountRepository) {

        this.transactionRepository = transactionRepository;
        this.accountRepository = accountRepository;
    }

    @Override
    public List<Transactions> getAllTransactions()
            throws SQLException {

        return transactionRepository.findAll();
    }
    @Override
public Transactions getTransactionById(int transactionId)
        throws SQLException {

    System.out.println("REQUESTED ID: " + transactionId);

    List<Transactions> all = transactionRepository.findAll();

    System.out.println("TOTAL TRANSACTIONS: " + all.size());

    for (Transactions t : all) {
        System.out.println(
            "DB ID: " + t.getTransactionId()
            + " AMOUNT: " + t.getAmount()
        );
    }

    Transactions result =
            transactionRepository.findByTransactionId(transactionId);

    System.out.println("QUERY RESULT: " + result);

    return result;
}
@Override
@Transactional
public int addTransaction(Transactions transaction)
        throws SQLException {

    Accounts account = accountRepository.findById(transaction.getAccountId()).orElse(null);

    if (account != null) {

        double balance = account.getBalance();
        double amount = transaction.getAmount();

        if ("CREDIT".equalsIgnoreCase(
                transaction.getTransactionType())) {

            account.setBalance(balance + amount);

        } else if ("DEBIT".equalsIgnoreCase(
                transaction.getTransactionType())) {

            account.setBalance(balance - amount);

        } else {
            throw new IllegalArgumentException(
                    "Invalid transaction type");
        }

        accountRepository.save(account);
    }

    Transactions saved = transactionRepository.save(transaction);

    return saved.getTransactionId();
}
    @Override
    public void updateTransaction(Transactions transaction)
            throws SQLException {

        transactionRepository.save(transaction);
    }

    @Override
    public void deleteTransaction(int transactionId)
            throws SQLException {

        transactionRepository.deleteById(transactionId);
    }

    @Override
    public List<Transactions> getTransactionsByCustomerId(int customerId)throws SQLException {

        List<Transactions> result = new ArrayList<>();

        List<Accounts> accounts =
                accountRepository.getAccountsByCustomerCustomerId(customerId);

        for (Accounts account : accounts) {

            List<Transactions> transactions =transactionRepository.findByAccountsAccountId(account.getAccountId());

            result.addAll(transactions);
        }

        return result;
    }
}