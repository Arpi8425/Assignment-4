package com.smartbank.models;

public class SavingsAccount extends Account {

    public SavingsAccount(String accNo, String name, double balance) {
        super(accNo, name, balance);
    }

    @Override
    public double calculateMonthlyInterest() {
        return balance * (0.04 / 12);
    }

    public void applyCashback(String type) {
        if ("basic".equalsIgnoreCase(type)) {
            balance += 50;
        }
    }

    public void applyCashback(String type, double percent) {
        if ("premium".equalsIgnoreCase(type)) {
            balance += (balance * percent / 100);
        }
    }
}
