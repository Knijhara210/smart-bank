
/*SmartBank/
│
├── src/
│   ├── main/
│   │   └── Main.java
│   │
│   ├── model/
│   │   ├── User.java  done
│   │   ├── Customer.java done
│   │   ├── Admin.java   done
│   │   ├── Account.java  done
│   │   ├── SavingsAccount.java  done
│   │   ├── CurrentAccount.java  done
│   │   ├── FixedDeposit.java   done 
│   │   ├── Transaction.java    done 
│   │   ├── Loan.java   done 
│   │   ├── BillPayment.java
│   │   └── Notification.java  for future
│   │
│   ├── service/
│   │   ├── CustomerService.java  done
│   │   ├── AccountService.java   done
│   │   ├── TransactionService.java done
│   │   ├── LoanService.java simplified done 
│   │   ├── FDService.java  done 
│   │   ├── ATMService.java for future 
│   │   ├── CreditScoreService.java   for future
│   │   └── PaymentService.java
│   │
│   ├── repository/
│   │   ├── CustomerRepository.java
│   │   ├── AccountRepository.java
│   │   ├── TransactionRepository.java
│   │   ├── FileCustomerRepository.java
│   │   ├── FileAccountRepository.java
│   │   ├── MySQLCustomerRepository.java  for future
│   │   └── MySQLAccountRepository.java  for future
│   │
│   ├── ui/
│   │   ├── ConsoleMenu.java  done 
│   │   ├── LoginFrame.java   done 
│   │   ├── CustomerDashboard.java   
│   │   └── AdminDashboard.java
│   │
│   ├── database/
│   │   └── DatabaseConnection.java   for fuure with sql right now filemangemnet 
│   │
│   └── exception/
│       ├── InsufficientBalanceException.java
│       ├── InvalidAccountException.java
│       └── InvalidAmountException.java
│
└── data/
    ├── customers.txt
    ├── accounts.txt
    └── transactions.txt*/
import java.util.*;
import model.user;
import model.Customer;
import model.admin;
import model.account;
import model.savingsaccount;
import model.currentaccount;
import java.math.BigDecimal;
import model.FixedDeposit;
import service.FDService;
import console.ConsoleMenu;
public class main 
{

    public static void main ( String[] args) 
    {
  ConsoleMenu menu = new ConsoleMenu();

        menu.start();
        

    }
}