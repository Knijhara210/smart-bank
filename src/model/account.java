
package model;

import java.math.BigDecimal;
import java.io.Serializable;

// Abstract parent class
public abstract class account implements Serializable {

    private static final long serialVersionUID = 1L;

    private String accountNumber;
    private BigDecimal balance;

    // Constructor
    public account(String accountNumber, BigDecimal balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    // Deposit money
    public void deposit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) > 0) {
            balance = balance.add(amount);
            System.out.println("Deposit successful!");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdraw money
    public void withdraw(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (amount.compareTo(balance) > 0) {
            System.out.println("Insufficient balance!");
        } else {
            balance = balance.subtract(amount);
            System.out.println("Withdrawal successful!");
        }
    }

    // Abstract methods
    public abstract String getAccountType();

    public abstract BigDecimal calculateInterest();
}
