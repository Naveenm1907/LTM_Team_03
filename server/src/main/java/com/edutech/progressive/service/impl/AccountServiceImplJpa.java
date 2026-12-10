package com.edutech.progressive.service.impl;


import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.edutech.progressive.entity.Accounts;
import com.edutech.progressive.repository.AccountRepository;

@Service
public class AccountServiceImplJpa {

    @Autowired
    private AccountRepository accountRepository;

    public List<Accounts> getAllAccounts()throws SQLException {

        return accountRepository.findAll();
    }

    public List<Accounts> getAccountsByUser(int userId)throws SQLException {
            List<Accounts> all = accountRepository.findAll();
    List<Accounts> result = new ArrayList<>();

    for (Accounts a : all) {
        if (a.getCustomerId() == userId) {  
            result.add(a);
        }
    }
    return result;
}

    public Accounts getAccountById(int accountId)throws SQLException {

        return accountRepository.findById(accountId)
                .orElse(null);
    }

    public int addAccount(Accounts accounts)throws SQLException {

        Accounts saved = accountRepository.save(accounts);

        return saved.getAccountId();
    }

    public void updateAccount(Accounts accounts)
            throws SQLException {

        accountRepository.save(accounts);
    }

    public void deleteAccount(int accountId)
            throws SQLException {

        accountRepository.deleteById(accountId);
    }

    public List<Accounts> getAllAccountsSortedByBalance()throws SQLException {
        return accountRepository.findAll(Sort.by(Sort.Direction.ASC, "balance")
        );
    }
}