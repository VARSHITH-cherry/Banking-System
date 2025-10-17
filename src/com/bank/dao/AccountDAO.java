package com.bank.dao;
import com.bank.DB;
import com.bank.models.Account;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class AccountDAO {
    public static int createAccount(String name, double initial) throws SQLException {
        String sql = "INSERT INTO accounts(name,balance) VALUES(?,?)";
        try (Connection c = DB.getConnection(); PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, name); ps.setDouble(2, initial); ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        return -1;
    }
    public static Account findById(int accNo) throws SQLException {
        String sql = "SELECT * FROM accounts WHERE account_no=?";
        try (Connection c = DB.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, accNo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return new Account(rs.getInt("account_no"), rs.getString("name"), rs.getDouble("balance"));
            }
        }
        return null;
    }
    public static void updateBalance(int accNo, double newBalance) throws SQLException {
        String sql = "UPDATE accounts SET balance=? WHERE account_no=?";
        try (Connection c = DB.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setDouble(1, newBalance); ps.setInt(2, accNo); ps.executeUpdate();
        }
    }
    public static List<Account> listAll() throws SQLException {
        List<Account> list = new ArrayList<>();
        String sql = "SELECT * FROM accounts";
        try (Connection c = DB.getConnection(); PreparedStatement ps = c.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(new Account(rs.getInt("account_no"), rs.getString("name"), rs.getDouble("balance")));
        }
        return list;
    }
}
