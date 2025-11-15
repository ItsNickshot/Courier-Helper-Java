/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.it2023077;

/**
 *
 * @author it2023077
 */
public class Driver {
    // Instance variables for the Driver class
    private int ID;
    private String driverFirstName;
    private String driverLastName;
    private String driverAddress;
    private String driverEmail;
    private String TaxNumber;
    private String VehiclePlate;
    private Boolean DeliversToLockers;
    private Boolean DeliversToHome;

    // Constructor with parameters to initialize a Driver object
    public Driver(int ID, String driverFirstName, String driverLastName, String driverAddress, String driverEmail, String TaxNumber, String VehiclePlate, Boolean DeliversToLockers, Boolean DeliversToHome) {
        this.ID = ID;
        this.driverFirstName = driverFirstName;
        this.driverLastName = driverLastName;
        this.driverAddress = driverAddress;
        this.driverEmail = driverEmail;
        this.TaxNumber = TaxNumber;
        this.VehiclePlate = VehiclePlate;
        this.DeliversToLockers = DeliversToLockers;
        this.DeliversToHome = DeliversToHome;
    }

    // Default constructor
    public Driver() {
    }

    // Getter for ID
    public int getID() {
        return ID;
    }

    // Setter for ID
    public void setID(int ID) {
        this.ID = ID;
    }

    // Getter for driver's first name
    public String getDriverFirstName() {
        return driverFirstName;
    }

    // Setter for driver's first name
    public void setDriverFirstName(String driverFirstName) {
        this.driverFirstName = driverFirstName;
    }

    // Getter for driver's last name
    public String getDriverLastName() {
        return driverLastName;
    }

    // Setter for driver's last name
    public void setDriverLastName(String driverLastName) {
        this.driverLastName = driverLastName;
    }

    // Getter for driver's address
    public String getDriverAddress() {
        return driverAddress;
    }

    // Setter for driver's address
    public void setDriverAddress(String driverAddress) {
        this.driverAddress = driverAddress;
    }

    // Getter for driver's email
    public String getDriverEmail() {
        return driverEmail;
    }

    // Setter for driver's email
    public void setDriverEmail(String driverEmail) {
        this.driverEmail = driverEmail;
    }

    // Getter for tax number
    public String getTaxNumber() {
        return TaxNumber;
    }

    // Setter for tax number
    public void setTaxNumber(String TaxNumber) {
        this.TaxNumber = TaxNumber;
    }

    // Getter for vehicle plate
    public String getVehiclePlate() {
        return VehiclePlate;
    }

    // Setter for vehicle plate
    public void setVehiclePlate(String VehiclePlate) {
        this.VehiclePlate = VehiclePlate;
    }

    // Getter for delivers to lockers
    public Boolean getDeliversToLockers() {
        return DeliversToLockers;
    }

    // Setter for delivers to lockers
    public void setDeliversToLockers(Boolean DeliversToLockers) {
        this.DeliversToLockers = DeliversToLockers;
    }

    // Getter for delivers to home
    public Boolean getDeliversToHome() {
        return DeliversToHome;
    }

    // Setter for delivers to home
    public void setDeliversToHome(Boolean DeliversToHome) {
        this.DeliversToHome = DeliversToHome;
    }

    // Override toString method to provide a string representation of the Driver object
    @Override
    public String toString() {
        return "Driver ID " + ID + " {" + "Driver Name = " + driverFirstName + " " + driverLastName + " , Address = " + driverAddress + " , Email = " + driverEmail + ", TaxNumber = " + TaxNumber + ", Vehicle Plate = " + VehiclePlate + ", Delivers To Lockers = " + DeliversToLockers + ", Delivers To Home = " + DeliversToHome + '}';
    }
}