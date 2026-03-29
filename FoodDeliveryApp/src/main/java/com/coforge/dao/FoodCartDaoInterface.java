package com.coforge.dao;

import java.util.List;

import com.coforge.entities.FoodCart;
import com.coforge.entities.Item;

public interface FoodCartDaoInterface {
	public FoodCart addItemToCart(long customerId, Item item);
    public FoodCart getCartByCustomer(long customerId);
    public void clearCart(long customerId);
    public List<Item> getItemsInCart(long customerId);
}