package com.edutech.progressive.dao;
import com.edutech.progressive.entity.Transactions;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAOImpl implements TransactionDAO {

    private Connection connection;

    public TransactionDAOImpl(Connection connection) {
        this.connection = connection;
    }

    // 1. GET ALL TRANSACTIONS
    @Override
    public List<Transactions> getAllTransactions() throws SQLException {

        List<Transactions> transactions = new ArrayList<>();

        String sql = "SELECT * FROM transactions";

        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Transactions transaction = new Transactions();

                transaction.setTransactionId(
                        rs.getInt("transaction_id"));

                transaction.setAccountId(rs.getInt("account_id"));

                // Add the remaining fields based on your
                // Transactions entity and database columns.

                transactions.add(transaction);
            }
        }

        return transactions;
    }


    // 2. FIND TRANSACTION BY ID
    @Override
    public Transactions getTransactionById(int transactionId)
            throws SQLException {

        String sql =
            "SELECT * FROM transactions WHERE transaction_id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, transactionId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Transactions transaction = new Transactions();

                    transaction.setTransactionId(
                            rs.getInt("transaction_id"));

                    transaction.setAccountId(rs.getInt("account_id"));

                    // Set remaining fields here.

                    return transaction;
                }
            }
        }

        return null;
    }


    // 3. ADD TRANSACTION
    @Override
    public int addTransaction(Transactions transaction)
            throws SQLException {
                String sql = "INSERT INTO transactions(account_id, amount, transaction_date, transaction_type) VALUES(?,?,?,?)";
        try (PreparedStatement ps = connection.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {
                    ps.setInt(1, transaction.getAccountId());
ps.setDouble(2, transaction.getAmount());
ps.setTimestamp(3, new Timestamp(transaction.getTransactionDate().getTime()));
ps.setString(4, transaction.getTransactionType());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {

                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }

        return -1;
    }


    // 4. UPDATE TRANSACTION
    @Override
    public void updateTransaction(Transactions transaction)
            throws SQLException {
                String sql = "UPDATE transactions SET account_id=?, amount=?, transaction_date=?, transaction_type=? WHERE transaction_id=?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, transaction.getAccountId());
ps.setDouble(2, transaction.getAmount());
ps.setTimestamp(3, new Timestamp(transaction.getTransactionDate().getTime()));
ps.setString(4, transaction.getTransactionType());
ps.setInt(5, transaction.getTransactionId());
            ps.executeUpdate();
        }
    }


    // 5. DELETE TRANSACTION BY ID
    @Override
    public void deleteTransaction(int transactionId)
            throws SQLException {

        String sql =
            "DELETE FROM transactions WHERE transaction_id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, transactionId);

            ps.executeUpdate();
        }
    }
}