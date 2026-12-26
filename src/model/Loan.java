
package model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class Loan implements Serializable {

    private static final long serialVersionUID = 1L;

    private String loanId;
    private BigDecimal loanAmount;
    private BigDecimal interestRate;
    private int tenureYears;
    private String status;

    // Constructor
    public Loan(String loanId,
                BigDecimal loanAmount,
                BigDecimal interestRate,
                int tenureYears) {

        if (loanAmount == null ||
                loanAmount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Loan amount must be greater than zero.");
        }

        if (interestRate == null ||
                interestRate.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Interest rate cannot be negative.");
        }

        if (tenureYears <= 0) {
            throw new IllegalArgumentException(
                    "Tenure must be greater than zero.");
        }

        this.loanId = loanId;
        this.loanAmount = loanAmount;
        this.interestRate = interestRate;
        this.tenureYears = tenureYears;
        this.status = "APPROVED";
    }

    // Getters
    public String getLoanId() {
        return loanId;
    }

    public BigDecimal getLoanAmount() {
        return loanAmount;
    }

    public BigDecimal getInterestRate() {
        return interestRate;
    }

    public int getTenureYears() {
        return tenureYears;
    }

    public String getStatus() {
        return status;
    }

    // Calculate monthly EMI
    public BigDecimal calculateEMI() {

        int months = tenureYears * 12;

        BigDecimal monthlyRate = interestRate.divide(
                new BigDecimal("1200"),
                10,
                RoundingMode.HALF_UP
        );

        // Special case: zero interest
        if (monthlyRate.compareTo(BigDecimal.ZERO) == 0) {
            return loanAmount.divide(
                    BigDecimal.valueOf(months),
                    2,
                    RoundingMode.HALF_UP
            );
        }

        // EMI formula
        double rate = monthlyRate.doubleValue();
        double factor = Math.pow(1 + rate, months);

        double emi = loanAmount.doubleValue()
                * rate * factor / (factor - 1);

        return BigDecimal.valueOf(emi)
                .setScale(2, RoundingMode.HALF_UP);
    }

    // Display loan details
    public void displayDetails() {

        System.out.println("----------------------------");
        System.out.println("Loan ID: " + loanId);
        System.out.println("Loan Amount: Rs. " + loanAmount);
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Tenure: " + tenureYears + " years");
        System.out.println("Monthly EMI: Rs. " + calculateEMI());
        System.out.println("Status: " + status);
        System.out.println("----------------------------");
    }
}
