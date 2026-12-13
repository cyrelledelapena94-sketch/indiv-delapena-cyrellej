package com.joysistvi.s13.activity;

public class UserAccount {

    // Private variables para sa encapsulation
    private String firstName;
    private String middleName;
    private String lastName;
    private String address;
    private String email;
    private String password;

    // Parameterized constructor
    public UserAccount(String firstName, String middleName, String lastName,
                       String address, String email, String password) {

        // Gamit ang setters para ma-check agad ang validation
        this.setFirstName(firstName);
        this.setMiddleName(middleName);
        this.setLastName(lastName);
        this.setAddress(address);
        this.setEmail(email);
        this.setPassword(password);
    }

    // Getter at Setter ng firstName
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    // Getter at Setter ng middleName
    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    // Getter at Setter ng lastName
    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    // Getter at Setter ng address
    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    // Getter at Setter ng email
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {

        // Dapat may @ ang email
        if (email.contains("@")) {
            this.email = email;
        } else {
            System.out.println("Invalid email format.");
            this.email = null;
        }
    }

    // Getter at Setter ng password
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {

        // Dapat higit sa 8 characters
        if (password.length() > 8) {
            this.password = password;
        } else {
            System.out.println("Password must be longer than 8 characters.");
            this.password = null;
        }
    }

    // Ipi-print ang account details
    @Override
    public String toString() {
        return "\n=== Account Details ===" +
                "\nFull Name: " + firstName + " " + middleName + " " + lastName +
                "\nEmail: " + email +
                "\nAddress: " + address;
    }
}
