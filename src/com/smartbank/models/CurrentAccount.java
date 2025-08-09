package com.smartbank.models;

public class CurrentAccount extends Account {

    public CurrentAccount(String accNo, String name, double balance) {
        super(accNo, name, balance);
    }

    @Override
    public double calculateMonthlyInterest() {
        return balance * (0.03 / 12);
    }
}
