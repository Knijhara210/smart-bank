package service;

import model.Transaction;
import model.account;
import model.savingsaccount;
import model.currentaccount;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AccountService  implements Serializable{


    private static final long serialVersionUID = 1L;

    // Stores accounts belonging to each customer
    private Map<Integer, List<account>> customerAccounts = new HashMap<>();
    // Stores transaction history for each customer


  // Stores transaction history for each customer
  private Map<Integer, List<Transaction>> transactionHistory = new HashMap<>();

  // Generates transaction IDs
   private int nextTransactionId = 1;

    // Generates unique account numbers
    private int nextAccountNumber = 100001;

    // Creates a new bank account
    public account createAccount(int customerId, String accountType,BigDecimal initialBalance) 
    {
        if (initialBalance.compareTo(BigDecimal.ZERO) < 0) 
        {
            System.out.println("Initial balance cannot be negative.");
            return null;
        }

        String accountNumber = String.valueOf(nextAccountNumber);

        account newAccount;

        if (accountType.equalsIgnoreCase("savings")) {

            newAccount = new savingsaccount(
                accountNumber,
                initialBalance,
                new BigDecimal("4.0")
            );

        } else if (accountType.equalsIgnoreCase("current")) {

            newAccount = new currentaccount(
                accountNumber,
                initialBalance
            );

        } else {
            System.out.println("Invalid account type.");
            return null;
        }

        // Add the account to this customer's account list
        customerAccounts
            .computeIfAbsent(customerId, id -> new ArrayList<>())
            .add(newAccount);

        nextAccountNumber++;

        System.out.println("\nAccount created successfully!");
        System.out.println("Account Number: " + accountNumber);

        return newAccount;
    }

    // Returns all accounts belonging to a customer
    public List<account> getAccountsByCustomerId(int customerId) {

        return customerAccounts.getOrDefault(
            customerId,
            new ArrayList<>()
        );
    }

   
// Finds an account using its account number across all customers
private account findAccountByNumber(String accountNumber) {

    for (List<account> accounts : customerAccounts.values()) {

        for (account acc : accounts) {

            if (acc.getAccountNumber().equals(accountNumber)) {
                return acc;
            }
        }
    }

    return null;
}
 

// Deposits money into a customer's own account
public void depositMoney(int customerId, String accountNumber,
                         BigDecimal amount) 
{

    // Check whether the amount is valid
    if (amount.compareTo(BigDecimal.ZERO) <= 0) {
        System.out.println("Deposit amount must be greater than zero.");
        return;
    }

    // Search only this customer's accounts
    List<account> accounts = getAccountsByCustomerId(customerId);

    for (account acc : accounts) {

        if (acc.getAccountNumber().equals(accountNumber)) {

            // Deposit money into the selected account
            acc.deposit(amount);
           
            // Record the successful deposit
             recordTransaction(customerId, accountNumber, "DEPOSIT", amount);

            System.out.println("Updated Balance: Rs. " + acc.getBalance());
            return;
        }
    }

    System.out.println("Account not found under your Customer ID.");
}

     
public void withdrawMoney(int customerId, String accountNumber,
                          BigDecimal amount) {

    // Check whether the withdrawal amount is valid
    if (amount.compareTo(BigDecimal.ZERO) <= 0) {
        System.out.println("Withdrawal amount must be greater than zero.");
        return;
    }

    // Get accounts belonging to this customer
    List<account> accounts = getAccountsByCustomerId(customerId);

    // Find the selected account
    for (account acc : accounts) {

        if (acc.getAccountNumber().equals(accountNumber)) {

            // Check whether sufficient balance is available
            if (amount.compareTo(acc.getBalance()) > 0) {
                System.out.println("Insufficient balance!");
                return;
            }

            // Withdraw the money
            acc.withdraw(amount);
         
            // Record the successful withdrawal
            recordTransaction(customerId, accountNumber, "WITHDRAWAL", amount);

            System.out.println("Updated Balance: Rs. " + acc.getBalance());
            return;
        }
    }

    System.out.println("Account not found under your Customer ID.");
}


// Transfers money between two customers' accounts
public void transferMoney(int senderCustomerId, String senderAccountNumber, 
String receiverAccountNumber,BigDecimal amount) 
{

    // 1. Validate transfer amount
    if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
        System.out.println("Transfer amount must be greater than zero.");
        return;
    }

    // 2. Prevent transferring to the same account
    if (senderAccountNumber.equals(receiverAccountNumber)) {
        System.out.println("Cannot transfer to the same account.");
        return;
    }

    // 3. Find sender's account only among their own accounts
    account senderAccount = null;

    List<account> senderAccounts =
            getAccountsByCustomerId(senderCustomerId);

    for (account acc : senderAccounts) {
        if (acc.getAccountNumber().equals(senderAccountNumber)) {
            senderAccount = acc;
            break;
        }
    }

    if (senderAccount == null) {
        System.out.println("Your source account was not found.");
        return;
    }

    // 4. Find receiver's account across all customers
    account receiverAccount =
            findAccountByNumber(receiverAccountNumber);

    if (receiverAccount == null) {
        System.out.println("Recipient account does not exist.");
        return;
    }

    // 5. Check sender's balance
    if (amount.compareTo(senderAccount.getBalance()) > 0) {
        System.out.println("Insufficient balance!");
        return;
    }

    // 6. Perform the transfer
    senderAccount.withdraw(amount);
    receiverAccount.deposit(amount);

    // 7. Record both transactions
    recordTransaction(
            senderCustomerId,
            senderAccountNumber,
            "TRANSFER_SENT",
            amount
    );

    // Find the recipient's customer ID
    int receiverCustomerId = -1;

    for (Map.Entry<Integer, List<account>> entry
            : customerAccounts.entrySet()) {

        if (entry.getValue().contains(receiverAccount)) {
            receiverCustomerId = entry.getKey();
            break;
        }
    }

    if (receiverCustomerId != -1) {
        recordTransaction(
                receiverCustomerId,
                receiverAccountNumber,
                "TRANSFER_RECEIVED",
                amount
        );
    }

    // 8. Display confirmation
    System.out.println("\nTransfer successful!");
    System.out.println("Amount transferred: Rs. " + amount);
    System.out.println("From account: " + senderAccountNumber);
    System.out.println("To account: " + receiverAccountNumber);
    System.out.println("Your updated balance: Rs. "
            + senderAccount.getBalance());
}


    // Displays all accounts belonging to a customer
    public void displayAccounts(int customerId) 
    {


        List<account> accounts = getAccountsByCustomerId(customerId);

        if (accounts.isEmpty()) {
            System.out.println("No bank accounts found.");
            return;
        }

        System.out.println("\n======= ACCOUNT DETAILS =======");

        for (account account : accounts) {

            System.out.println("-------------------------------");
            System.out.println("Account Number: " + account.getAccountNumber());
            System.out.println("Account Type: " + account.getAccountType());
            System.out.println("Balance: Rs. " + account.getBalance());
        }

        System.out.println("-------------------------------");
    }
       
           private void recordTransaction(int customerId,String accountNumber,String type, BigDecimal amount)
{

    Transaction transaction = new Transaction(
            nextTransactionId++,
            accountNumber,
            type,
            amount
    );

    transactionHistory
            .computeIfAbsent(customerId, id -> new ArrayList<>())
            .add(transaction);
}


    // Records a successful bill payment
    public void recordBillPayment(int customerId,
                              String accountNumber,
                              BigDecimal amount) 
{

    recordTransaction(
            customerId,
            accountNumber,
            "BILL_PAYMENT",
            amount
    );
}    

    public void displayTransactionHistory(int customerId) 
{
    
    List<Transaction> transactions =
            transactionHistory.get(customerId);

    if (transactions == null || transactions.isEmpty()) 
    {
        System.out.println("\nNo transactions found.");
        return;
    }

    System.out.println("\n======= TRANSACTION HISTORY =======");

    for (Transaction transaction : transactions) 
    {
        transaction.displayDetails();
    }

    System.out.println("-----------------------------------");
}


public void displayAllAccounts() {

    if (customerAccounts.isEmpty()) {
        System.out.println("No bank accounts found.");
        return;
    }

    System.out.println("\n======= ALL BANK ACCOUNTS =======");

    for (Map.Entry<Integer, List<account>> entry
            : customerAccounts.entrySet()) {

        int customerId = entry.getKey();

        for (account acc : entry.getValue()) {

            System.out.println("------------------------------");
            System.out.println("Customer ID: " + customerId);
            System.out.println("Account Number: " +
                    acc.getAccountNumber());
            System.out.println("Account Type: " +
                    acc.getAccountType());
            System.out.println("Balance: Rs. " +
                    acc.getBalance());
        }
    }

    System.out.println("------------------------------");
}

}
