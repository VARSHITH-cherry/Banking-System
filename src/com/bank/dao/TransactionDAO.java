package com.bank.dao;
import com.bank.DB;
import java.sql.*;
public class TransactionDAO {
    public static void addTransaction(int accountNo, String type, double amount) throws SQLException {
        String sql = "INSERT INTO transactions(account_no,type,amount) VALUES(?,?,?)";
        try (Connection c = DB.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, accountNo); ps.setString(2, type); ps.setDouble(3, amount); ps.executeUpdate();
        }
    }
}
