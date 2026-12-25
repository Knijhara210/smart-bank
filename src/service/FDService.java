
package service;

import model.account;
import model.FixedDeposit;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FDService  implements Serializable {


    private static final long serialVersionUID = 1L;

    // Store Fixed Deposits separately for each customer
    private Map<Integer, List<FixedDeposit>> customerFDs =
            new HashMap<>();

    // Generate unique FD IDs
    private int nextFDNumber = 1;

    // Create a Fixed Deposit
    public FixedDeposit createFD(
            int customerId,
            account account,
            BigDecimal principal,
            BigDecimal interestRate,
            int tenureYears) {

        // Check whether the account exists
        if (account == null) {
            System.out.println("Invalid account.");
            return null;
        }

        // Check whether the principal is positive
        if (principal == null ||
                principal.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("FD amount must be greater than zero.");
            return null;
        }

        // Check available balance
        if (principal.compareTo(account.getBalance()) > 0) {
            System.out.println("Insufficient account balance!");
            return null;
        }

        // Generate FD ID
        String fdId = "FD" + nextFDNumber;

        // Create the FD object
        FixedDeposit fd;

        try {
            fd = new FixedDeposit(
                    fdId,
                    principal,
                    interestRate,
                    tenureYears
            );
        } catch (IllegalArgumentException e) {
            System.out.println("Unable to create FD: " + e.getMessage());
            return null;
        }

        // Deduct principal from the selected account
        account.withdraw(principal);

        // Store FD under the customer's ID
        customerFDs
                .computeIfAbsent(customerId, id -> new ArrayList<>())
                .add(fd);

        nextFDNumber++;

        System.out.println("\nFixed Deposit created successfully!");
        System.out.println("Your FD ID: " + fdId);

        fd.displayDetails();

        return fd;
    }

    // Display only the selected customer's Fixed Deposits
    public void displayCustomerFDs(int customerId) {

        List<FixedDeposit> fds = customerFDs.get(customerId);

        if (fds == null || fds.isEmpty()) {
            System.out.println("\nNo Fixed Deposits found.");
            return;
        }

        System.out.println("\n======= YOUR FIXED DEPOSITS =======");

        for (FixedDeposit fd : fds) {
            System.out.println("----------------------");
            fd.displayDetails();
        }
    }
}
