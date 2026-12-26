package model;

public class admin extends user {

    private String department;

    // Constructor
    public admin(int userId, String username,
                 String department) {

        super(userId, username);

        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public void displayDetails() {

        super.displayDetails();

        System.out.println("Department: " + department);
    }
}