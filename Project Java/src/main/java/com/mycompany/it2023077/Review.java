/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.it2023077;

/**
 * @author it2023077
 */
public class Review {
    // Instance variables for the Review class
    private int ID;
    private float rating;
    private Customer customer;

    // Constructor with parameters to initialize a Review object
    public Review(int ID, float rating, Customer customer) {
        this.ID = ID;
        this.rating = rating;
        this.customer = customer;
    }
    
    // Default constructor
    public Review() {
        
    }

    // Getter for ID
    public int getID() {
        return ID;
    }

    // Setter for ID
    public void setID(int ID) {
        this.ID = ID;
    }

    // Getter for rating
    public float getRating() {
        return rating;
    }

    // Setter for rating
    public void setRating(float rating) {
        this.rating = rating;
    }

    // Getter for customer
    public Customer getCustomer() {
        return customer;
    }

    // Setter for customer
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }  
}
