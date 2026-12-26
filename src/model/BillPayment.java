
package model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class BillPayment implements Serializable {

    private static final long serialVersionUID = 1L;

    private String paymentId;
    private int customerId;
    private String accountNumber;
    private String paymentType;
    private String referenceNumber;
    private BigDecimal amount;
    private LocalDateTime paymentDate;

    public BillPayment(String paymentId, int customerId,
                       String accountNumber, String paymentType,
                       String referenceNumber, BigDecimal amount) {

        this.paymentId = paymentId;
        this.customerId = customerId;
        this.accountNumber = accountNumber;
        this.paymentType = paymentType;
        this.referenceNumber = referenceNumber;
        this.amount = amount;
        this.paymentDate = LocalDateTime.now();
    }

    public String getPaymentId() {
        return paymentId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getPaymentType() {
        return paymentType;
    }

    public String getReferenceNumber() {
        return referenceNumber;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public LocalDateTime getPaymentDate() {
        return paymentDate;
    }

    public void displayDetails() {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        System.out.println("------------------------------");
        System.out.println("Payment ID: " + paymentId);
        System.out.println("Payment Type: " + paymentType);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Consumer/Mobile Number: " + referenceNumber);
        System.out.println("Amount: Rs. " + amount);
        System.out.println("Payment Date: " +
                paymentDate.format(formatter));
        System.out.println("Status: SUCCESS");
        System.out.println("------------------------------");
    }
}
