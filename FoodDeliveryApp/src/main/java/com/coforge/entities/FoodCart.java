package com.coforge.entities;


import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class FoodCart {
 
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long cartId; 
 
    @OneToOne
    @JoinColumn(name = "customer_id") 
    private Customer customer;
 
    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "cart_id") 
    private List<Item> itemList= new ArrayList<>();
}