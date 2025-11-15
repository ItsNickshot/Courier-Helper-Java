/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.it2023077;

/**
 *
 * @author it2023077
 */
public class Customer {

    // Instance variables for the Customer class
    int ID;
    private String CustFirstName;
    private String CustLastName;
    private String CustAddress;
    private String CustEmail;

    // Constructor with parameters to initialize a Customer object
    public Customer(int ID, String CustFirstName, String CustLastName, String CustAddress, String CustEmail) {
        this.ID = ID;
        this.CustFirstName = CustFirstName;
        this.CustLastName = CustLastName;
        this.CustAddress = CustAddress;
        this.CustEmail = CustEmail;
    }

    // Default constructor
    public Customer() {
    }

    // Getter for ID
    public int getID() {
        return ID;
    }

    // Setter for ID
    public void setID(int ID) {
        this.ID = ID;
    }
    
    // Getter for customer's first name
    public String getCustFirstName() {
        return CustFirstName;
    }

    // Setter for customer's first name
    public void setCustFirstName(String CustFirstName) {
        this.CustFirstName = CustFirstName;
    }

    // Getter for customer's last name
    public String getCustLastName() {
        return CustLastName;
    }

    // Setter for customer's last name
    public void setCustLastName(String CustLastName) {
        this.CustLastName = CustLastName;
    }

    // Getter for customer's address
    public String getCustAddress() {
        return CustAddress;
    }

    // Setter for customer's address
    public void setCustAddress(String CustAddress) {
        this.CustAddress = CustAddress;
    }

    // Getter for customer's email
    public String getCustEmail() {
        return CustEmail;
    }

    // Setter for customer's email
    public void setCustEmail(String CustEmail) {
        this.CustEmail = CustEmail;
    }

    // Override toString method to provide a string representation of the Customer object
    @Override
    public String toString() {
        return "Customer ID " + ID + " { Name: " + CustFirstName + " " + CustLastName + " Address: " + CustAddress + " Email: " + CustEmail + " }";
    }
}

