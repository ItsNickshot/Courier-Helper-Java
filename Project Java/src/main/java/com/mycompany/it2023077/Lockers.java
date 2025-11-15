/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.it2023077;

import java.util.ArrayList;

/**
 * @author it2023077
 */
public class Lockers {
    // Instance variables for the Lockers class
    private int ID;
    private String LockerAddress;
    private int totalLockers;
    private ArrayList<Boolean> LockerAvailability = new ArrayList<Boolean>(totalLockers);

    // Constructor with parameters to initialize a Lockers object
    public Lockers(int ID, String LockerAddress, int totalLockers) {
        this.ID = ID;
        this.LockerAddress = LockerAddress;
        this.totalLockers = totalLockers;
        for (int i = 0; i < totalLockers; i++) {
            LockerAvailability.add(true);
        }
    }

    // Default constructor
    public Lockers() {
    }

    // Getter for ID
    public int getID() {
        return ID;
    }

    // Setter for ID
    public void setID(int ID) {
        this.ID = ID;
    }

    // Getter for locker address
    public String getLockerAddress() {
        return LockerAddress;
    }

    // Setter for locker address
    public void setLockerAddress(String LockerAddress) {
        this.LockerAddress = LockerAddress;
    }

    // Getter for total lockers
    public int getTotalLockers() {
        return totalLockers;
    }

    // Setter for total lockers
    public void setTotalLockers(int totalLockers) {
        this.totalLockers = totalLockers;
    }

    // Getter for locker availability list
    public ArrayList<Boolean> getLockerAvailability() {
        return LockerAvailability;
    }

    // Setter for locker availability list
    public void setLockerAvailability(ArrayList<Boolean> LockerAvailability) {
        this.LockerAvailability = LockerAvailability;
    }

    // Method to get the first available locker and mark it as occupied
    public boolean getAvailableLocker() {
        for (int i = 0; i < LockerAvailability.size(); i++) {
            if (LockerAvailability.get(i)) {
                LockerAvailability.set(i, false);
                return true;
            }
        }
        return false;
    }

    // Method to set the first occupied locker to empty
    public boolean setFirstLockerToEmpty() {
        for (int i = 0; i < LockerAvailability.size(); i++) {
            if (!LockerAvailability.get(i)) {
                LockerAvailability.set(i, true);
                return true;
            }
        }
        return false;
    }

    // Override toString method to provide a string representation of the Lockers object
    @Override
    public String toString() {
        return "Lockers " + "ID " + ID + " { LockerAddress = " + LockerAddress + ", totalLockers = " + totalLockers + ", LockerAvailability = " + LockerAvailability + '}';
    }
}
