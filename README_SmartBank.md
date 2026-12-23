# SmartBank -- Digital Banking Management System

A console-based banking management system developed in Java. The project
demonstrates core Object-Oriented Programming (OOP) concepts and basic
banking operations. It is designed as an academic project and uses Java
object serialization for local data storage.

## Features

### Customer features

-   Register a new customer.
-   Log in using a customer ID.
-   Open savings and current accounts.
-   View account details and balances.
-   Deposit and withdraw money.
-   Transfer money between accounts.
-   View transaction history.
-   Create fixed deposits and view maturity calculations.
-   Apply for loans and view loan details.
-   Pay electricity bills and make mobile recharges through a simulated
    payment system.

### Admin features

-   Admin login.
-   View all registered customers.
-   Search for a customer.
-   View all bank accounts.

### Data storage

-   Saves customer, account, fixed-deposit, loan, and bill-payment
    service data in local `.dat` files.
-   Uses Java object serialization to save and load application data.

## Technologies Used

-   **Language:** Java
-   **JDK:** JDK 25
-   **IDE:** Visual Studio Code
-   **Concepts:** Classes and objects, encapsulation, inheritance,
    abstraction, polymorphism, collections, exception handling, and file
    handling through object serialization.

## Project Structure

``` text
SmartBank/
├── src/
│   ├── Main.java
│   ├── model/
│   │   ├── user.java
│   │   ├── Customer.java
│   │   ├── admin.java
│   │   ├── account.java
│   │   ├── savingsaccount.java
│   │   ├── currentaccount.java
│   │   ├── Transaction.java
│   │   ├── FixedDeposit.java
│   │   ├── Loan.java
│   │   └── BillPayment.java
│   ├── service/
│   │   ├── CustomerService.java
│   │   ├── AccountService.java
│   │   ├── FDService.java
│   │   ├── LoanService.java
│   │   ├── BillPaymentService.java
│   │   └── FileStorageService.java
│   └── console/
│       ├── ConsoleMenu.java
│       └── CustomerDashboard.java
├── data/
│   ├── customers.dat
│   ├── accounts.dat
│   ├── fixedDeposits.dat
│   ├── loans.dat
│   └── billPayments.dat
└── README.md
```

*The exact files in the folders may vary slightly as the project is
updated.*

## Requirements

-   Java Development Kit (JDK) installed.
-   A terminal or command prompt.
-   Visual Studio Code is recommended, but it is not required.

Check that Java is installed:

``` bash
java -version
javac -version
```

## How to Run

1.  Open the SmartBank project folder in Visual Studio Code.
2.  Open the integrated terminal.
3.  Move to the project root folder. This is the folder that contains
    `src`.
4.  Compile the source files:

``` bash
javac -d out src/Main.java src/model/*.java src/service/*.java src/console/*.java
```

5.  Run the application:

``` bash
java -cp out main
```

> **Note:** The run command above uses the main class name `main`, as
> used in the current project setup. If the class name or package
> declaration is changed, update the run command accordingly.

## How to Use

When the application starts, the main menu provides these options:

1.  Customer Login
2.  Admin Login
3.  Register New Customer
4.  Exit

### Customer workflow

1.  Register a customer if you do not already have a customer ID.
2.  Log in with the customer ID.
3.  Select an operation from the customer dashboard.
4.  Follow the prompts shown in the terminal.
5.  Log out when you finish.

The customer dashboard includes account details, deposits, withdrawals,
transfers, transaction history, fixed deposits, loan management, bill
payments, and opening a new bank account.

### Admin login

The current development version uses these demo credentials:

-   **Username:** `admin`
-   **Password:** `admin123`

Change these credentials before sharing the project if you do not want
to expose the development login.

## Data Storage

SmartBank uses Java serialization to store service objects in `.dat`
files inside the `data` folder. The application loads saved data when it
starts and saves data at the configured save points.

The `.dat` files are binary files. They are not intended to be read as
ordinary text files. Do not edit them manually.

## Important Notes and Limitations

-   This is an educational banking simulation. It is not intended for
    real financial transactions.
-   Bill payments and mobile recharges are simulated. The application
    does not connect to actual payment providers.
-   Loan approval and fixed-deposit calculations are part of the project
    logic. They do not represent real bank decisions or offers.
-   The current admin credentials are hardcoded for demonstration.
-   Java serialization is used for local persistence. It is not a secure
    storage solution for a production banking system.
-   The project does not currently use a database or a graphical user
    interface.

## Possible Future Improvements

-   Add a database such as MySQL.
-   Add secure password storage and role-based access control.
-   Add input validation and stronger error handling.
-   Add automated unit tests.
-   Add a graphical user interface.
-   Integrate real payment services only in a properly secured and
    authorised environment.

## Author

**Name:**  KESHAV NIJHARA

------------------------------------------------------------------------

*SmartBank is an academic project created to practise Java programming
and Object-Oriented Programming concepts.*
