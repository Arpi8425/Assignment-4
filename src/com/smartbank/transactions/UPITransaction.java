package com.smartbank.transactions;

import com.smartbank.logger.Logger;

public class UPITransaction implements TransactionProcessor, Logger {

    private double balance = 0;

    @Override
    public void process(double amount) {
        if (TransactionProcessor.validate(amount)) {
            balance += amount;
            logInfo("UPI Transaction processed: ₹" + amount);
        }
    }

    @Override
    public boolean refund(double amount) {
        if (amount <= balance) {
            balance -= amount;
            logInfo("UPI Refund successful: ₹" + amount);
            return true;
        }
        return false;
    }
}
