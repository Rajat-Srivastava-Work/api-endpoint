package com.coforge.entities;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity

public class Restaurants
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long restaurantId;

	private String restaurantName;
	private String managerName;

	private String contactNumber;
	private String password;

    @OneToOne
    @JoinColumn(name = "address_id")
    private Address address;

	@OneToMany(mappedBy="restaurant", cascade = CascadeType.ALL)
	private List<Item> itemList;

	public Restaurants(String restaurantName, String managerName, String contactNumber, String password,
			Address address) {
		super();
		this.restaurantName = restaurantName;
		this.managerName = managerName;
		this.contactNumber = contactNumber;
		this.password = password;
		this.address = address;
	}
	
	
}
