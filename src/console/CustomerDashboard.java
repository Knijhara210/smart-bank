package console;

import model.Customer;
import service.AccountService;
import service.FDService;
import java.math.BigDecimal;
import java.util.Scanner;
import service.LoanService;
import service.BillPaymentService;

public class CustomerDashboard 
{

    public void showMenu(Customer customer, Scanner sc,
                         AccountService accountService,
                         FDService fdService,
                         LoanService loanService,
                         BillPaymentService billPaymentService) 
    {

        int choice = 0;

        do {
            System.out.println("\n================================");
            System.out.println("       SMARTBANK DASHBOARD");
            System.out.println("================================");
            System.out.println("Welcome, " + customer.getUsername());
            System.out.println("--------------------------------");
            System.out.println("1. View Account Details");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Fund Transfer");
            System.out.println("5. Transaction History");
            System.out.println("6. Fixed Deposit");
            System.out.println("7. Loan Management");
            System.out.println("8. Bill Payment");
            //System.out.println("9. ATM Services");
            System.out.println("9. Open New Bank Account");
            System.out.println("10. Logout");
            System.out.println("================================");
            System.out.print("Enter your choice: ");

            String input = sc.nextLine();

            try {
                choice = Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            switch (choice) {

                case 1:
                    accountService.displayAccounts(customer.getUserId());
                    break;

                case 2:
                      depositMoney(customer, sc, accountService);
                     break;

               case 3:
               withdrawMoney(customer, sc, accountService);
                 break;

                case 4:

                   System.out.println("\n======= FUND TRANSFER =======");

                   accountService.displayAccounts(customer.getUserId());

                     System.out.print("Enter your source account number: ");
                    String senderAccount = sc.nextLine();

                    System.out.print("Enter recipient account number: ");
                    String receiverAccount = sc.nextLine();

                    System.out.print("Enter transfer amount: Rs. ");
                    BigDecimal amount = new BigDecimal(sc.nextLine());

                    accountService.transferMoney(
                    customer.getUserId(),
                    senderAccount,
                    receiverAccount,
                    amount
                    );

                    break;

                case 5:
                      accountService.displayTransactionHistory(customer.getUserId());
                        break;
                     
                 case 6:
                     createFixedDeposit(customer, sc, accountService, fdService);
                     viewFixedDeposits(customer, fdService);
                      break;

                 case 7:
                    
                        loanManagement(customer, sc, loanService);
                        break;
                     
                case 8:
                   
                    billPaymentMenu(customer,sc,accountService,billPaymentService );
                     break;

                //case 9:
                   // System.out.println("ATM services will be implemented next.");
                   // break;

                case 9:
                    openNewAccount(customer, sc, accountService);
                    break;

                case 10:
                    System.out.println("Logging out...");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 10);
    }

    private void openNewAccount(Customer customer, Scanner sc,
                                AccountService accountService) 
    {

        System.out.println("\n======= OPEN NEW BANK ACCOUNT =======");
        System.out.println("1. Savings Account");
        System.out.println("2. Current Account");

        System.out.print("Choose account type: ");
        String typeChoice = sc.nextLine().trim();

        String accountType;

        if (typeChoice.equals("1")) {
            accountType = "savings";
        } else if (typeChoice.equals("2")) {
            accountType = "current";
        } else {
            System.out.println("Invalid account type selection.");
            return;
        }

        System.out.print("Enter initial deposit amount: Rs. ");
        String amountInput = sc.nextLine().trim();

        try {
            BigDecimal initialBalance = new BigDecimal(amountInput);

            accountService.createAccount(
                customer.getUserId(),
                accountType,
                initialBalance
            );

        } catch (NumberFormatException e) {
            System.out.println("Invalid amount. Please enter a valid number.");
        }
    }
private void depositMoney(Customer customer, Scanner sc,
                          AccountService accountService) 
{

    System.out.println("\n======= DEPOSIT MONEY =======");

    // Display the customer's accounts
    accountService.displayAccounts(customer.getUserId());

    // Check whether the customer has an account
    if (accountService.getAccountsByCustomerId(
            customer.getUserId()).isEmpty()) {

        return;
    }

    System.out.print("\nEnter account number: ");
    String accountNumber = sc.nextLine().trim();

    System.out.print("Enter deposit amount: Rs. ");
    String amountInput = sc.nextLine().trim();

    try {

        BigDecimal amount = new BigDecimal(amountInput);

        accountService.depositMoney(
            customer.getUserId(),
            accountNumber,
            amount
        );

    } catch (NumberFormatException e) {

        System.out.println("Invalid amount. Please enter a valid number.");
    }
    

 

}

private void withdrawMoney(Customer customer, Scanner sc,
                           AccountService accountService) 
{

    System.out.println("\n======= WITHDRAW MONEY =======");

    // Display the customer's accounts
    accountService.displayAccounts(customer.getUserId());

    // Stop if the customer has no accounts
    if (accountService.getAccountsByCustomerId(
            customer.getUserId()).isEmpty()) {
        return;
    }

    // Ask for account number
    System.out.print("\nEnter account number: ");
    String accountNumber = sc.nextLine().trim();

    // Ask for withdrawal amount
    System.out.print("Enter withdrawal amount: Rs. ");
    String amountInput = sc.nextLine().trim();

    try {
        BigDecimal amount = new BigDecimal(amountInput);

        accountService.withdrawMoney(
                customer.getUserId(), accountNumber, amount);

    } catch (NumberFormatException e) {
        System.out.println("Invalid amount. Please enter a valid number.");
    }
}

       private void createFixedDeposit(
        Customer customer,
        Scanner sc,
        AccountService accountService,
        FDService fdService) 
{

        System.out.println("\n======= CREATE FIXED DEPOSIT =======");

        // Display customer's bank accounts
        accountService.displayAccounts(customer.getUserId());

        // Check whether customer has an account
        if (accountService.getAccountsByCustomerId(
            customer.getUserId()).isEmpty())
    {
        System.out.println("Please open a bank account first.");
        return;
    }

        // Select account
        System.out.print("\nEnter account number: ");
        String accountNumber = sc.nextLine().trim();

        // Find the selected account
        model.account selectedAccount = null;

        for (model.account acc :
            accountService.getAccountsByCustomerId(
                    customer.getUserId())) 
      {

        if (acc.getAccountNumber().equals(accountNumber)) 
        {
            selectedAccount = acc;
            break;
        }
      }

       if (selectedAccount == null) 
    {
        System.out.println("Account not found.");
        return;
    }

        // Enter principal amount
        System.out.print("Enter FD amount: Rs. ");
        String principalInput = sc.nextLine().trim();

        // Enter tenure
        System.out.print("Enter tenure in years: ");
        String tenureInput = sc.nextLine().trim();

    try {
        BigDecimal principal = new BigDecimal(principalInput);
        int tenureYears = Integer.parseInt(tenureInput);

        // Interest rate: 7% for this project simulation
        BigDecimal interestRate = new BigDecimal("7.0");

        fdService.createFD(
                customer.getUserId(),
                selectedAccount,
                principal,
                interestRate,
                tenureYears
        );

    } catch (NumberFormatException e) {
        System.out.println("Please enter a valid amount and tenure.");
    }
}
   
        private void viewFixedDeposits(
        Customer customer,
        FDService fdService) 
    {

    System.out.println("\n======= MY FIXED DEPOSITS =======");

    fdService.displayCustomerFDs(customer.getUserId());
    }

private void loanManagement(
        Customer customer,
        Scanner sc,
        LoanService loanService) {

    int choice = 0 ;

    do {
        System.out.println("\n======= LOAN MANAGEMENT =======");
        System.out.println("1. Apply for Loan");
        System.out.println("2. View My Loans");
        System.out.println("3. Back to Dashboard");
        System.out.print("Enter your choice: ");

        String input = sc.nextLine().trim();

        try {
            choice = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
            continue;
        }

        switch (choice) {

            case 1:
                applyForLoan(customer, sc, loanService);
                break;

            case 2:
                loanService.displayCustomerLoans(
                        customer.getUserId());
                break;

            case 3:
                System.out.println("Returning to dashboard...");
                break;

            default:
                System.out.println("Invalid choice.");
        }

    } while (choice != 3);
}

private void applyForLoan(
        Customer customer,
        Scanner sc,
        LoanService loanService) {

    System.out.println("\n======= APPLY FOR LOAN =======");

    try {

        System.out.print("Enter loan amount: Rs. ");
        BigDecimal amount =
                new BigDecimal(sc.nextLine().trim());

        System.out.print("Enter annual interest rate (%): ");
        BigDecimal interestRate =
                new BigDecimal(sc.nextLine().trim());

        System.out.print("Enter loan tenure (years): ");
        int tenure =
                Integer.parseInt(sc.nextLine().trim());

        loanService.applyForLoan(
                customer.getUserId(),
                amount,
                interestRate,
                tenure
        );

    } catch (NumberFormatException e) {

        System.out.println(
                "Invalid input. Please enter valid numbers.");

    }
}

 
private void billPaymentMenu(
        Customer customer,
        Scanner sc,
        AccountService accountService,
        BillPaymentService billPaymentService) {

    int choice = 0;

    do {
        System.out.println("\n======= BILL PAYMENT =======");
        System.out.println("1. Electricity Bill");
        System.out.println("2. Mobile Recharge");
        System.out.println("3. View Payment History");
        System.out.println("4. Back to Dashboard");
        System.out.print("Enter your choice: ");

        String input = sc.nextLine().trim();

        try {
            choice = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
            continue;
        }

        switch (choice) {

            case 1:
                processBillPayment(
                        customer, sc, accountService,
                        billPaymentService, "ELECTRICITY"
                );
                break;

            case 2:
                processBillPayment(
                        customer, sc, accountService,
                        billPaymentService, "MOBILE RECHARGE"
                );
                break;

            case 3:
                billPaymentService.displayPaymentHistory(
                        customer.getUserId()
                );
                break;

            case 4:
                System.out.println("Returning to dashboard...");
                break;

            default:
                System.out.println("Invalid choice.");
        }

    } while (choice != 4);
}


private void processBillPayment(
        Customer customer,
        Scanner sc,
        AccountService accountService,
        BillPaymentService billPaymentService,
        String paymentType) {

    System.out.println("\n======= " + paymentType + " =======");

    if (accountService.getAccountsByCustomerId(
            customer.getUserId()).isEmpty()) {

        System.out.println("You do not have a bank account.");
        return;
    }

    try {
        System.out.println("\nYour Bank Accounts:");
        accountService.displayAccounts(customer.getUserId());

        System.out.print("Enter account number: ");
        String accountNumber = sc.nextLine().trim();

        System.out.print(
                paymentType.equals("ELECTRICITY")
                ? "Enter electricity consumer number: "
                : "Enter 10-digit mobile number: "
        );

        String referenceNumber = sc.nextLine().trim();

        if (paymentType.equals("MOBILE RECHARGE") &&
                !referenceNumber.matches("[0-9]{10}")) {

            System.out.println("Please enter a valid 10-digit mobile number.");
            return;
        }

        System.out.print("Enter payment amount: Rs. ");
        BigDecimal amount = new BigDecimal(sc.nextLine().trim());

        billPaymentService.makePayment(
                customer.getUserId(),
                accountNumber,
                paymentType,
                referenceNumber,
                amount,
                accountService
        );

    } catch (NumberFormatException e) {
        System.out.println("Invalid amount. Please enter a valid number.");
    }
}


}
