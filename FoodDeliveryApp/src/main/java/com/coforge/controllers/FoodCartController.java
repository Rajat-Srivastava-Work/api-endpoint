package com.coforge.controllers;
 
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
 
import com.coforge.dtos.AddToCartDTO;
import com.coforge.entities.FoodCart;
import com.coforge.entities.Item;
import com.coforge.services.FoodCartService;
 
@RestController
@RequestMapping("/api/cart")
@CrossOrigin
public class FoodCartController {
 
    @Autowired
    private FoodCartService cartService;
 
    @PostMapping("/add/{customerId}")
    public FoodCart addItem(@PathVariable long customerId, @RequestBody AddToCartDTO cartDto) {
        return cartService.addItemToCart(customerId, cartDto);
    }
 
    @GetMapping("/{customerId}")
    public FoodCart getCart(@PathVariable long customerId) {
        return cartService.getCartByCustomer(customerId);
    }

    @GetMapping("/view/{customerId}")
    public FoodCart viewCart(@PathVariable long customerId) {
        return cartService.getCartByCustomer(customerId);
    }
   
    @GetMapping("/items/{customerId}")
    public List<Item> getItems(@PathVariable long customerId) {
        return cartService.getItemsInCart(customerId);
    }
 
    
    @DeleteMapping("/clear/{customerId}")
    public String clear(@PathVariable long customerId) {
        cartService.clearCart(customerId);
        return "Cart cleared for customer: " + customerId;
    }
}