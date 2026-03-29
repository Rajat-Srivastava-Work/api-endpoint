package com.coforge.dao;
 
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
 
import com.coforge.entities.FoodCart;
import com.coforge.entities.Item;
import com.coforge.repository.FoodCartRepository;
import com.coforge.repository.CustomerRepository;
 
@Repository
public class FoodCartDao implements FoodCartDaoInterface {
 
    @Autowired
    FoodCartRepository cartRepo;
 
    @Autowired
    CustomerRepository customerRepo;
 
    @Override
    public FoodCart addItemToCart(long customerId, Item item) {
        FoodCart cart = cartRepo.findByCustomer_Customerid(customerId)
                .orElseGet(() -> {
                    FoodCart newCart = new FoodCart();
                    newCart.setCustomer(customerRepo.findById(customerId).get());
                    return newCart;
                });
 
        cart.getItemList().add(item);
        return cartRepo.save(cart);
    }
 
    @Override
    public FoodCart getCartByCustomer(long customerId) {
        return cartRepo.findByCustomer_Customerid(customerId).orElse(null);
    }
 
    @Override
    public void clearCart(long customerId) {
        FoodCart cart = getCartByCustomer(customerId);
        if (cart != null) {
            cart.getItemList().clear();
            cartRepo.save(cart);
        }
    }
 
    @Override
    public List<Item> getItemsInCart(long customerId) {
        FoodCart cart = getCartByCustomer(customerId);
        return (cart != null) ? cart.getItemList() : null;
    }
}