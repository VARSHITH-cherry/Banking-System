package com.bank;
import com.bank.ui.BankingUI;
import javax.swing.SwingUtilities;
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BankingUI());
    }
}
