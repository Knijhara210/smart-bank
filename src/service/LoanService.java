
package service;

import model.Loan;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LoanService implements Serializable{


    private static final long serialVersionUID = 1L;

    // Store loans separately for each customer
    private Map<Integer, List<Loan>> customerLoans =
            new HashMap<>();

    // Generate unique loan IDs
    private int nextLoanNumber = 1;

    // Apply for a new loan
    public Loan applyForLoan(
            int customerId,
            BigDecimal loanAmount,
            BigDecimal interestRate,
            int tenureYears) {

        try {

            // Generate loan ID
            String loanId = "LN" + nextLoanNumber;

            // Create loan
            Loan loan = new Loan(
                    loanId,
                    loanAmount,
                    interestRate,
                    tenureYears
            );

            // Store loan under customer's ID
            customerLoans
                    .computeIfAbsent(customerId,
                            id -> new ArrayList<>())
                    .add(loan);

            nextLoanNumber++;

            System.out.println("\nLoan application successful!");
            System.out.println("Your Loan ID: " + loanId);

            loan.displayDetails();

            return loan;

        } catch (IllegalArgumentException e) {

            System.out.println(
                    "Loan application failed: " + e.getMessage());

            return null;
        }
    }

    // Display loans belonging to a customer
    public void displayCustomerLoans(int customerId) {

        List<Loan> loans = customerLoans.get(customerId);

        if (loans == null || loans.isEmpty()) {

            System.out.println("\nNo loan records found.");
            return;
        }

        System.out.println("\n======= YOUR LOANS =======");

        for (Loan loan : loans) {
            loan.displayDetails();
        }
    }
}


