/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.it2023077;



/**
 * @author it2023077
 */
public class Order {
    // Instance variables for the Order class
    int ID;
    private Customer customer;
    private String dateTime;
    private Product[] products;
    private int[] quantities;
    private String address;
    private Lockers locker;
    private boolean status;
    private Driver driver;

    // Constructor with parameters to initialize an Order object
    public Order(int ID, Customer customer, String dateTime, Product[] products, int[] quantities, String address, Lockers locker, boolean status, Driver driver) {
        this.ID = ID;
        this.customer = customer;
        this.dateTime = dateTime;
        this.products = products;
        this.quantities = quantities;
        this.address = address;
        this.locker = locker;
        this.status = status;
        this.driver = driver;
    }

    // Default constructor
    public Order() {
    }

    // Getter for ID
    public int getID() {
        return ID;
    }

    // Setter for ID
    public void setID(int ID) {
        this.ID = ID;
    }

    // Getter for customer
    public Customer getCustomer() {
        return customer;
    }

    // Setter for customer
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    // Getter for date and time
    public String getDateTime() {
        return dateTime;
    }

    // Setter for date and time
    public void setDateTime(String dateTime) {
        this.dateTime = dateTime;
    }

    // Getter for products
    public Product[] getProducts() {
        return products;
    }

    // Setter for products
    public void setProducts(Product[] products) {
        this.products = products;
    }

    // Getter for quantities
    public int[] getQuantities() {
        return quantities;
    }

    // Setter for quantities
    public void setQuantities(int[] quantities) {
        this.quantities = quantities;
    }

    // Getter for address
    public String getAddress() {
        return address;
    }

    // Setter for address
    public void setAddress(String address) {
        this.address = address;
    }

    // Getter for locker
    public Lockers getLocker() {
        return locker;
    }

    // Setter for locker
    public void setLocker(Lockers locker) {
        this.locker = locker;
    }

    // Getter for status
    public boolean getStatus() {
        return status;
    }

    // Setter for status
    public void setStatus(boolean status) {
        this.status = status;
    }

    // Getter for driver
    public Driver getDriver() {
        return driver;
    }

    // Setter for driver
    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    // Override toString method to provide a string representation of the Order object
    @Override
    public String toString() {
        return "Order ID: " + ID + " { Driver: " + driver.getDriverFirstName() + " " + driver.getDriverLastName() + " Address: " + address + " Order status: Completed }";
    }
}
