
package model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class FixedDeposit implements Serializable {

    private static final long serialVersionUID = 1L;

    private String fdId;
    private BigDecimal principal;
    private BigDecimal interestRate;
    private int tenureYears;

    // Constructor
    public FixedDeposit(String fdId, BigDecimal principal,
                        BigDecimal interestRate, int tenureYears) {

        if (principal.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Principal must be positive.");
        }

        if (interestRate.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Interest rate cannot be negative.");
        }

        if (tenureYears <= 0) {
            throw new IllegalArgumentException("Tenure must be at least one year.");
        }

        this.fdId = fdId;
        this.principal = principal;
        this.interestRate = interestRate;
        this.tenureYears = tenureYears;
    }

    // Getter methods
    public String getFdId() {
        return fdId;
    }

    public BigDecimal getPrincipal() {
        return principal;
    }

    public BigDecimal getInterestRate() {
        return interestRate;
    }

    public int getTenureYears() {
        return tenureYears;
    }

    // Calculate simple interest
    public BigDecimal calculateInterest() {

        return principal
                .multiply(interestRate)
                .multiply(BigDecimal.valueOf(tenureYears))
                .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
    }

    // Calculate final maturity amount
    public BigDecimal calculateMaturityAmount() {
        return principal.add(calculateInterest());
    }

    // Display FD details
    public void displayDetails() {

        System.out.println("FD ID: " + fdId);
        System.out.println("Principal: Rs. " + principal);
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Tenure: " + tenureYears + " years");
        System.out.println("Interest Earned: Rs. " + calculateInterest());
        System.out.println("Maturity Amount: Rs. " + calculateMaturityAmount());
    }
}
