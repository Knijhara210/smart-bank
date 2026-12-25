package service;

import model.Customer;
import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

public class CustomerService implements Serializable  {

        private static final long serialVersionUID = 1L;
            
    private List<Customer> customers = new ArrayList<>();

    private int nextCustomerId = 101;

    public Customer registerCustomer(String username, String phone, String address) {

        // Check whether username already exists
        for (Customer customer : customers) {
            if (customer.getUsername().equalsIgnoreCase(username)) {
                System.out.println("Username already exists!");
                return null;
            }
        }

        // Create a new customer
        Customer newCustomer = new Customer(
            nextCustomerId,
            username,
            phone,
            address
        );

        // Store customer in the list
        customers.add(newCustomer);

        nextCustomerId++;

        System.out.println("\nCustomer registered successfully!");
        System.out.println("Your Customer ID is: " + newCustomer.getUserId());

        return newCustomer;
    }
      public Customer findCustomerById(int customerId) 
      {

       for (Customer customer : customers) 
        {

            if (customer.getUserId() == customerId)  
            {
            return customer;
            }
        }

        return null;
      }
    public void displayAllCustomers() {

        if (customers.isEmpty()) {
            System.out.println("No customers registered yet.");
            return;
        }

        for (Customer customer : customers) {
            System.out.println("-------------------------");
            customer.displayDetails();
        }
    }
}