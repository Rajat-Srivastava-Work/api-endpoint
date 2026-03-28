package com.coforge.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer itemId;

    private String itemName;
    private String category;
    private Integer quantity;
    private Integer cost;

    @JsonIgnore
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name="restaurantId")
    private Restaurants restaurant;

	public Item(String itemName, String category, Integer quantity, Integer cost) {
		super();
		this.itemName = itemName;
		this.category = category;
		this.quantity = quantity;
		this.cost = cost;
	}
}