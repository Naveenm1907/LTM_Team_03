package com.edutech.progressive.service.impl;
import com.edutech.progressive.entity.*;
import java.util.List;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
public class AccountServiceImplArraylist {
    private static List<Accounts> accountList = new ArrayList<>();
    public List<Accounts> getAllAccounts() throws SQLException{
        return accountList;
    }
    public int addAccount(Accounts accounts) throws SQLException{
        accountList.add(accounts);
        return accountList.size();
    }
    public List<Accounts> getAllAccountsSortedByBalance() throws SQLException{
        Collections.sort(accountList);
        return accountList;
    }
    public void emptyArrayList() throws SQLException{
        accountList.clear();
    }
}