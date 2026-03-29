package com.coforge.services;
 
import com.coforge.dtos.AddToCartDTO;
import com.coforge.entities.FoodCart;
import com.coforge.entities.Item;
import java.util.List;
 
public interface FoodCartServiceInterface {
 
    public FoodCart addItemToCart(long customerId, AddToCartDTO cartDto);
    public FoodCart getCartByCustomer(long customerId);
    public void clearCart(long customerId);
    public List<Item> getItemsInCart(long customerId);
}