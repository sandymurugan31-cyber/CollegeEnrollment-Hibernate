package com.college.entity;

import jakarta.persistence.Embeddable;

@Embeddable
public class Residence {

    private String doorNo;
    private String street;
    private String city;
    private String pincode;

    // Default Constructor
    public Residence() {
    }

    // Parameterized Constructor
    public Residence(String doorNo, String street, String city, String pincode) {
        this.doorNo = doorNo;
        this.street = street;
        this.city = city;
        this.pincode = pincode;
    }

    // Getters and Setters

    public String getDoorNo() {
        return doorNo;
    }

    public void setDoorNo(String doorNo) {
        this.doorNo = doorNo;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    @Override
    public String toString() {
        return "Residence{" +
                "doorNo='" + doorNo + '\'' +
                ", street='" + street + '\'' +
                ", city='" + city + '\'' +
                ", pincode='" + pincode + '\'' +
                '}';
    }
}