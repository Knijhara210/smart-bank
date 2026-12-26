
package model;

import java.io.Serializable;

// Base class for all SmartBank users
public class user implements Serializable {

    private static final long serialVersionUID = 1L;

    // Private variables: Encapsulation
    private int userId;
    private String username;

    // Constructor
    public user(int userId, String username) {
        this.userId = userId;
        this.username = username;
    }

    // Getter for userId
    public int getUserId() {
        return userId;
    }

    // Getter for username
    public String getUsername() {
        return username;
    }

    // Display user information
    public void displayDetails() {
        System.out.println("User ID: " + userId);
        System.out.println("Username: " + username);
    }
}
