package com.smartbank.models;

public abstract class Account {
    protected String accountNumber;
    protected String customerName;
    protected double balance;

    public Account(String accNo, String name, double balance) {
        this.accountNumber = accNo;
        this.customerName = name;
        this.balance = balance;
    }

    public abstract double calculateMonthlyInterest();

    public void printAccountDetails() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return accountNumber + " | " + customerName + " | ₹" + balance;
    }

    public double getBalance() {
        return balance;
    }

    public String getCustomerName() {
        return customerName;
    }
}
