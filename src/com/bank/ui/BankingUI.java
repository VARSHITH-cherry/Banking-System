package com.bank.ui;
import com.bank.dao.AccountDAO;
import com.bank.dao.TransactionDAO;
import com.bank.models.Account;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;
public class BankingUI extends JFrame {
    private DefaultTableModel model;
    public BankingUI() {
        setTitle("Banking Management System"); setSize(800,600); setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8,8));
        JPanel top = new JPanel(new GridLayout(1,4,6,6));
        JButton create = new JButton("Create Account"); JButton deposit = new JButton("Deposit"); JButton withdraw = new JButton("Withdraw"); JButton refresh = new JButton("Refresh");
        top.add(create); top.add(deposit); top.add(withdraw); top.add(refresh);
        add(top, BorderLayout.NORTH);
        model = new DefaultTableModel(new Object[]{"Acc No","Name","Balance"},0){ public boolean isCellEditable(int r,int c){return false;} };
        JTable table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);
        create.addActionListener(e -> createAccountDialog());
        deposit.addActionListener(e -> depositDialog());
        withdraw.addActionListener(e -> withdrawDialog());
        refresh.addActionListener(e -> loadAccounts());
        loadAccounts();
        setLocationRelativeTo(null); setVisible(true);
    }
    private void createAccountDialog() {
        JTextField name = new JTextField(); JTextField init = new JTextField("0.0");
        int ok = JOptionPane.showConfirmDialog(this, new Object[]{"Name:", name, "Initial deposit:", init}, "Create Account", JOptionPane.OK_CANCEL_OPTION);
        if (ok==JOptionPane.OK_OPTION) {
            try {
                double amount = Double.parseDouble(init.getText().trim());
                int accNo = AccountDAO.createAccount(name.getText().trim(), amount);
                if (accNo>0) TransactionDAO.addTransaction(accNo, "DEPOSIT", amount);
                loadAccounts();
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Error: "+ex.getMessage()); }
        }
    }
    private void depositDialog() {
        JTextField acc = new JTextField(); JTextField amt = new JTextField();
        int ok = JOptionPane.showConfirmDialog(this, new Object[]{"Account No:", acc, "Amount:", amt}, "Deposit", JOptionPane.OK_CANCEL_OPTION);
        if (ok==JOptionPane.OK_OPTION) {
            try {
                int a = Integer.parseInt(acc.getText().trim()); double amount = Double.parseDouble(amt.getText().trim());
                Account ac = AccountDAO.findById(a); if (ac==null) { JOptionPane.showMessageDialog(this, "Account not found"); return; }
                double nb = ac.getBalance()+amount; AccountDAO.updateBalance(a, nb); TransactionDAO.addTransaction(a, "DEPOSIT", amount);
                loadAccounts();
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Error: "+ex.getMessage()); }
        }
    }
    private void withdrawDialog() {
        JTextField acc = new JTextField(); JTextField amt = new JTextField();
        int ok = JOptionPane.showConfirmDialog(this, new Object[]{"Account No:", acc, "Amount:", amt}, "Withdraw", JOptionPane.OK_CANCEL_OPTION);
        if (ok==JOptionPane.OK_OPTION) {
            try {
                int a = Integer.parseInt(acc.getText().trim()); double amount = Double.parseDouble(amt.getText().trim());
                Account ac = AccountDAO.findById(a); if (ac==null) { JOptionPane.showMessageDialog(this, "Account not found"); return; }
                if (ac.getBalance() < amount) { JOptionPane.showMessageDialog(this, "Insufficient funds"); return; }
                double nb = ac.getBalance() - amount; AccountDAO.updateBalance(a, nb); TransactionDAO.addTransaction(a, "WITHDRAW", amount);
                loadAccounts();
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Error: "+ex.getMessage()); }
        }
    }
    private void loadAccounts() {
        try {
            model.setRowCount(0);
            List<com.bank.models.Account> list = AccountDAO.listAll();
            for (com.bank.models.Account a : list) model.addRow(new Object[]{a.getAccountNo(), a.getName(), a.getBalance()});
        } catch (SQLException e) { JOptionPane.showMessageDialog(this, "DB Error: "+e.getMessage()); }
    }
}
