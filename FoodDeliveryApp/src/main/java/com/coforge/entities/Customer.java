package com.coforge.entities;

import jakarta.persistence.CascadeType;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class Customer {
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
private long customerid;
private String firstName;
private String lastName;
private int  age;
private String mobileNumber;

@OneToOne(cascade = CascadeType.ALL)
@JoinColumn(name = "address_id")

private Caddress address;
private String email;
private String password;
public Customer(String firstName, String lastName, int age, String mobileNumber, Caddress address, String email) {
	super();
	this.firstName = firstName;
	this.lastName = lastName;
	this.age = age;
	this.mobileNumber = mobileNumber;
	this.address = address;
	this.email = email;
}


}
