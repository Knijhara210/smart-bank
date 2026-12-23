
package console;

import java.util.*;

import service.CustomerService;
import service.AccountService;
import service.FDService;
import service.LoanService;
import service.BillPaymentService;
import service.FileStorageService;

import model.Customer;
import model.admin;

public class ConsoleMenu {

    private Scanner sc = new Scanner(System.in);

    // Banking services
    private CustomerService customerService = new CustomerService();
    private AccountService accountService = new AccountService();
    private FDService fdService = new FDService();
    private LoanService loanService = new LoanService();
    private BillPaymentService billPaymentService = new BillPaymentService();

    // File storage service
    private FileStorageService storageService = new FileStorageService();

    // Load previously saved data
    private void loadAllData() {

        Object customers = storageService.loadObject("customers.dat");
        Object accounts = storageService.loadObject("accounts.dat");
        Object fds = storageService.loadObject("fixedDeposits.dat");
        Object loans = storageService.loadObject("loans.dat");
        Object payments = storageService.loadObject("billPayments.dat");

        if (customers instanceof CustomerService) {
            customerService = (CustomerService) customers;
        }

        if (accounts instanceof AccountService) {
            accountService = (AccountService) accounts;
        }

        if (fds instanceof FDService) {
            fdService = (FDService) fds;
        }

        if (loans instanceof LoanService) {
            loanService = (LoanService) loans;
        }

        if (payments instanceof BillPaymentService) {
            billPaymentService = (BillPaymentService) payments;
        }
    }

    // Save all banking data
    private void saveAllData() {

        storageService.saveObject("customers.dat", customerService);
        storageService.saveObject("accounts.dat", accountService);
        storageService.saveObject("fixedDeposits.dat", fdService);
        storageService.saveObject("loans.dat", loanService);
        storageService.saveObject("billPayments.dat", billPaymentService);
    }

    public void start() {

        // Load data once when the application starts
        loadAllData();

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("       WELCOME TO SMARTBANK");
            System.out.println("================================");
            System.out.println("1. Customer Login");
            System.out.println("2. Admin Login");
            System.out.println("3. Register New Customer");
            System.out.println("4. Exit");
            System.out.println("================================");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    customerLogin();
                    break;

                case 2:
                    adminLogin();
                    break;

                case 3:
                    registerCustomer();
                    break;

                case 4:
                    saveAllData();
                    System.out.println("Thank you for using SmartBank!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 4);
    }

    private void customerLogin() {

        System.out.println("\n--- CUSTOMER LOGIN ---");

        System.out.print("Enter Customer ID: ");
        int id = sc.nextInt();

        Customer customer = customerService.findCustomerById(id);

        if (customer != null) {

            System.out.println("\nLogin successful!");

            CustomerDashboard dashboard = new CustomerDashboard();

            dashboard.showMenu(
                    customer,
                    sc,
                    accountService,
                    fdService,
                    loanService,
                    billPaymentService
            );

            // Save data after customer logs out
            saveAllData();

        } else {

            System.out.println("Customer not found!");
        }
    }

    private void adminLogin() {

        // Clear leftover newline
        sc.nextLine();

        System.out.println("\n======= ADMIN LOGIN =======");

        System.out.print("Enter admin username: ");
        String username = sc.nextLine().trim();

        System.out.print("Enter admin password: ");
        String password = sc.nextLine().trim();

        if (username.equals("admin") &&
                password.equals("admin123")) {

            admin administrator = new admin(
                    1,
                    "Administrator",
                    "System Administration"
            );

            System.out.println("\nAdmin login successful!");

            administrator.displayDetails();

            adminDashboard(administrator);

        } else {

            System.out.println("\nInvalid admin username or password.");
        }
    }

    private void registerCustomer() {

        sc.nextLine();

        System.out.println("\n--- CUSTOMER REGISTRATION ---");

        System.out.print("Enter username: ");
        String username = sc.nextLine();

        System.out.print("Enter phone number: ");
        String phone = sc.nextLine();

        System.out.print("Enter address: ");
        String address = sc.nextLine();

        Customer newCustomer =
                customerService.registerCustomer(username, phone, address);

        // Save only if registration succeeds
        if (newCustomer != null) {
            saveAllData();
        }
    }

    private void adminDashboard(admin administrator) {

        int choice = 0;

        do {

            System.out.println("\n================================");
            System.out.println("       SMARTBANK ADMIN");
            System.out.println("================================");
            System.out.println("1. View All Customers");
            System.out.println("2. Search Customer");
            System.out.println("3. View All Bank Accounts");
            System.out.println("4. Logout");
            System.out.println("================================");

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
                    customerService.displayAllCustomers();
                    break;

                case 2:

                    System.out.print("Enter Customer ID: ");

                    try {
                        int customerId =
                                Integer.parseInt(sc.nextLine().trim());

                        Customer customer =
                                customerService.findCustomerById(customerId);

                        if (customer != null) {
                            System.out.println("\nCustomer found:");
                            customer.displayDetails();
                        } else {
                            System.out.println("Customer not found.");
                        }

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid Customer ID.");
                    }

                    break;

                case 3:
                    accountService.displayAllAccounts();
                    break;

                case 4:
                    System.out.println("Admin logged out successfully.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 4);
    }
}
  