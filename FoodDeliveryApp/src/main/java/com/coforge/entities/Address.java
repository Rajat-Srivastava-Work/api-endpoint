package com.coforge.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long addressId;

    private String buildingName;
    private String streetNo;
    private String area;
    private String city;
    private String state;
    private String country;
    private String pincode;

    public Address(String buildingName, String streetNo, String area, String city, String state,
                   String country, String pincode) {
        this.buildingName = buildingName;
        this.streetNo = streetNo;
        this.area = area;
        this.city = city;
        this.state = state;
        this.country = country;
        this.pincode = pincode;
    }
}