package model;

// Customer inherits from User
public class Customer extends user {

    private String phone;
    private String address;

    // Constructor
    public Customer(int userId, String username, String phone, String address) 
    {

        // Call the parent class constructor
        super(userId, username);

        this.phone = phone;
        this.address = address;
    }

    // Getter methods
    public String getPhone()
    {
        return phone;
    }

    public String getAddress() 
    {
        return address;
    }

    // Display customer details
    @Override
    public void displayDetails() 
    {

        // Reuse User class method
        super.displayDetails();

        System.out.println("Phone: " + phone);
        System.out.println("Address: " + address);
    }
}