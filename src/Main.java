import com.smartbank.models.*;
import com.smartbank.transactions.*;
import com.smartbank.util.Constants;
import com.smartbank.util.InterestCalculator;
import com.smartbank.util.Utility;

import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        // Final constants
        System.out.println("Welcome to " + Constants.BANK_NAME + " | IFSC: " + Constants.IFSC_CODE);

        // Upcasting
        Account acc = new SavingsAccount("SB123", "Alice", 10000);

        // Downcasting
        if (acc instanceof SavingsAccount sa) {
            sa.applyCashback("premium", 2);
        }

        acc.printAccountDetails();

        // Enum switch-case
        AccountType type = AccountType.SAVINGS;
        switch (type) {
            case SAVINGS -> System.out.println("Savings Account: Earns 4% interest");
            case CURRENT -> System.out.println("Current Account: Business use, low interest");
            case LOAN -> System.out.println("Loan Account: 10% interest applicable");
        }

        // Print all account types
        for (AccountType t : AccountType.values()) {
            System.out.println(t + ": " + t.getInterestRate() + "%");
        }

        // Lambda usage
        InterestCalculator simpleInterest = (p, r, y) -> (p * r * y) / 100;
        InterestCalculator compoundInterest = (p, r, y) -> p * Math.pow((1 + r / 100), y) - p;

        System.out.println("Simple Interest: ₹" + simpleInterest.calculate(10000, 5, 2));
        System.out.println("Compound Interest: ₹" + compoundInterest.calculate(10000, 5, 2));

        // Transaction processing
        TransactionProcessor upi = new UPITransaction();
        TransactionProcessor card = new CardTransaction();

        upi.process(2000);
        card.process(5000);
        upi.refund(500);
        card.refund(1000);

        upi.printReceipt();

        // Varargs logger
        Utility.printMessages("Transaction summary:", "Processed 2 payments", "2 refunds issued");

        // Stream API
        List<TransactionProcessor> transactions = new ArrayList<>();
        transactions.add(upi);
        transactions.add(card);
        transactions.add(new UPITransaction());

        System.out.println("\nSuccessful Refund Classes:");
        transactions.stream()
                .filter(t -> t.refund(100))
                .map(t -> t.getClass().getSimpleName())
                .distinct()
                .forEach(System.out::println);

        long upiCount = transactions.stream()
                .filter(t -> t instanceof UPITransaction)
                .count();
        System.out.println("Total UPI Transactions: " + upiCount);

        System.out.println("Sorted Transaction Classes:");
        transactions.stream()
                .map(t -> t.getClass().getSimpleName())
                .sorted()
                .forEach(System.out::println);
    }
}
