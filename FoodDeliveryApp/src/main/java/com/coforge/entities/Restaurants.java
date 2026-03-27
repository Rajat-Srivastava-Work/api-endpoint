package com.coforge.entities;

import java.util.List;
import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
public class Restaurants {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long restaurantId;

    private String restaurantName;
    private String managerName;
    private String contactNumber;
    private String password;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "address_id")
    private Address address;

    @OneToMany(mappedBy="restaurant", cascade = CascadeType.ALL)
    private List<Item> itemList;

    public Restaurants(String restaurantName, String managerName, String contactNumber, String password,
                       Address address) {
        this.restaurantName = restaurantName;
        this.managerName = managerName;
        this.contactNumber = contactNumber;
        this.password = password;
        this.address = address;
    }
}
