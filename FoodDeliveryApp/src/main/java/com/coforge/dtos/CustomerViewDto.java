package com.coforge.dtos;

import com.coforge.entities.Caddress;

public class CustomerViewDto {

    private long customerId;

    private String firstName;

    private String lastName;

    private int age;

    private String mobileNumber;

    private Caddress address;

    public CustomerViewDto() {}

    public CustomerViewDto(long customerId, String firstName, String lastName, int age, String mobileNumber, Caddress address) {
        this.customerId = customerId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.mobileNumber = mobileNumber;
        this.address = address;
    }

    // Getters and setters
    public long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(long customerId) {
        this.customerId = customerId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public Caddress getAddress() {
        return address;
    }

    public void setAddress(Caddress address) {
        this.address = address;
    }
}