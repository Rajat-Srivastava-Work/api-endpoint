package com.coforge.entities;

import java.util.List;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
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
    @NotEmpty
    private String restaurantName;
    @NotEmpty
    private String managerName;
    @NotNull
    @NotBlank
    @NotEmpty
    @Size(min=10,max=10,message="mobile number must be 10 digits only")
    private String contactNumber;
    @Pattern(regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$",message = "Invalid email format")
    @NotBlank
    private String restaurantEmail;
    @NotBlank
    @NotEmpty
    @Size(min=3,max=20,message = "Password length should be 3 to 20")
    private String password;
    private String authorizationStatus = "PENDING";
    @Embedded
    private Address address;
    @OneToMany(mappedBy="restaurant", cascade = CascadeType.ALL)
    private List<Item> itemList;

    @PrePersist
    public void applyDefaultAuthorizationStatus() {
        if (authorizationStatus == null || authorizationStatus.isBlank()) {
            authorizationStatus = "PENDING";
        }
    }

    public Restaurants(String restaurantName, String managerName, String contactNumber, String password,
                       Address address) {
        this.restaurantName = restaurantName;
        this.managerName = managerName;
        this.contactNumber = contactNumber;
        this.password = password;
        this.address = address;
    }
}
