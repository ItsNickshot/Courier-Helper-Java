/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.it2023077;

/**
 *
 * @author it2023077
 */
public class Product {
    // Instance variables for the Product class
    private int ID;
    private String barcode;
    private String name;
    private String category;
    private String brand;
    
    // Constructor with parameters to initialize a Product object
    public Product(int ID, String barcode, String name, String category, String brand) {
        this.ID = ID;
        this.barcode = barcode;
        this.name = name;
        this.category = category;
        this.brand = brand;
    }

    // Getter for ID
    public int getID() {
        return ID;
    }

    // Setter for ID
    public void setID(int ID) {
        this.ID = ID;
    }

    // Getter for barcode
    public String getBarcode() {
        return barcode;
    }

    // Setter for barcode
    public void setBarcode(String barcode) {
        this.barcode = barcode;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Setter for name
    public void setName(String name) {
        this.name = name;
    }

    // Getter for category
    public String getCategory() {
        return category;
    }

    // Setter for category
    public void setCategory(String category) {
        this.category = category;
    }

    // Getter for brand
    public String getBrand() {
        return brand;
    }

    // Setter for brand
    public void setBrand(String brand) {
        this.brand = brand;
    }

    // Override toString method to provide a string representation of the Product object
    @Override
    public String toString() {
        return "Product ID " + ID + ": " + "barcode = " + barcode + ", name = " + name +".";
    }
}

