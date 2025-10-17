package com.bank.models;
import java.util.Date;
public class Transaction {
    private int id;
    private int accountNo;
    private String type;
    private double amount;
    private Date date;
    public Transaction() {}
    public Transaction(int id, int accountNo, String type, double amount, Date date) {
        this.id = id; this.accountNo = accountNo; this.type = type; this.amount = amount; this.date = date;
    }
}
