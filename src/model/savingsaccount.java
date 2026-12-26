package model;

import java.math.BigDecimal;

public class savingsaccount extends account {

    private BigDecimal interestRate;

    public savingsaccount(String accountNumber,
                          BigDecimal balance,
                          BigDecimal interestRate) {

        super(accountNumber, balance);
        this.interestRate = interestRate;
    }

    @Override
    public String getAccountType() {
        return "Savings Account";
    }

    @Override
    public BigDecimal calculateInterest() {

        // Simple annual interest calculation
        return getBalance()
                .multiply(interestRate)
                .divide(new BigDecimal("100"));
    }
}