package service;

import java.io.Serializable;
import model.BillPayment;
import model.account;
import  java.math.BigDecimal;
import  java.util.ArrayList;
import java.util.HashMap;
import  java.util.List;
import  java.util.Map;

public class BillPaymentService implements Serializable
{      

    private static final long serialVersionUID = 1L;

      // Stores bill payments separately for each customer
    private Map<Integer, List<BillPayment>> customerPayments =
            new HashMap<>();

    // Generates unique payment IDs
    private int nextPaymentNumber = 1;

    // Processes a bill payment
    public BillPayment makePayment(
            int customerId,
            String accountNumber,
            String paymentType,
            String referenceNumber,
            BigDecimal amount,
            AccountService accountService) {

        // 1. Validate amount
        if (amount == null ||
                amount.compareTo(BigDecimal.ZERO) <= 0) {

            System.out.println("Payment amount must be greater than zero.");
            return null;
        }

        // 2. Validate reference number
        if (referenceNumber == null ||
                referenceNumber.trim().isEmpty()) {

            System.out.println("Invalid consumer/mobile number.");
            return null;
        }

        // 3. Find the customer's own account
        account selectedAccount = null;

        List<account> accounts =
                accountService.getAccountsByCustomerId(customerId);

        for (account acc : accounts) {

            if (acc.getAccountNumber().equals(accountNumber)) {
                selectedAccount = acc;
                break;
            }
        }

        if (selectedAccount == null) {
            System.out.println("Account not found under your Customer ID.");
            return null;
        }

        // 4. Check sufficient balance
        if (amount.compareTo(selectedAccount.getBalance()) > 0) {

            System.out.println("Insufficient balance!");
            return null;
        }

        // 5. Deduct money from the account
        selectedAccount.withdraw(amount);

        // 6. Generate payment ID
        String paymentId = "BP" + nextPaymentNumber;

        // 7. Create payment record
        BillPayment payment = new BillPayment(
                paymentId,
                customerId,
                accountNumber,
                paymentType,
                referenceNumber.trim(),
                amount
        );

        // 8. Store payment under the customer
        customerPayments
                .computeIfAbsent(customerId, id -> new ArrayList<>())
                .add(payment);

        nextPaymentNumber++;

        // 9. Record transaction in AccountService history
        accountService.recordBillPayment(
                customerId,
                accountNumber,
                amount
        );

        // 10. Display confirmation
        System.out.println("\nBill payment successful!");
        payment.displayDetails();

        System.out.println("Updated Account Balance: Rs. " +
                selectedAccount.getBalance());

        return payment;
    }

    // Displays payment history of a customer
    public void displayPaymentHistory(int customerId) {

        List<BillPayment> payments =
                customerPayments.get(customerId);

        if (payments == null || payments.isEmpty()) {

            System.out.println("\nNo bill payments found.");
            return;
        }

        System.out.println("\n======= BILL PAYMENT HISTORY =======");

        for (BillPayment payment : payments) {
            payment.displayDetails();
        }
    }
}
