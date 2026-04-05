package com.coforge.services;
 
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coforge.dtos.AddToCartDTO;
import com.coforge.entities.Customer;
import com.coforge.entities.FoodCart;
import com.coforge.entities.Item;
import com.coforge.repository.CustomerRepository;
import com.coforge.repository.FoodCartRepository;
import com.coforge.repository.ItemRepository;
 
@Service
public class FoodCartService implements FoodCartServiceInterface {

    @Autowired
    private FoodCartRepository foodCartRepository;
    
    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private ItemRepository itemRepository;

    @Override
    public FoodCart addItemToCart(long customerId, AddToCartDTO cartDto) {
        // Fetch the item from restaurant's itemList to get price and details
        Item restaurantItem = itemRepository.findById(cartDto.getItemId())
                .orElseThrow(() -> new RuntimeException("Item not found with id: " + cartDto.getItemId()));

        // Create a new Item for the cart with the fetched details
        Item cartItem = new Item();
        cartItem.setItemId(null); // Ensure new ID is generated
        cartItem.setItemName(restaurantItem.getItemName());
        cartItem.setCategory(restaurantItem.getCategory());
        cartItem.setQuantity(cartDto.getQuantity());
        cartItem.setCost(restaurantItem.getCost()); // Price comes from restaurant's itemList
        cartItem.setRestaurant(restaurantItem.getRestaurant()); // keep restaurant link for order processing

        FoodCart cart = foodCartRepository.findByCustomer_Customerid(customerId)
                .orElseGet(() -> createCartForCustomer(customerId));
        cart.getItemList().add(cartItem);
        return foodCartRepository.save(cart);
    }
    
    private FoodCart createCartForCustomer(long customerId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + customerId));
        FoodCart newCart = new FoodCart();
        newCart.setCustomer(customer);
        return foodCartRepository.save(newCart);
    }
 
    @Override
    public FoodCart getCartByCustomer(long customerId) {
        return foodCartRepository.findByCustomer_Customerid(customerId)
                .orElseGet(() -> createCartForCustomer(customerId));
    }
 
    @Override
    public void clearCart(long customerId) {
        FoodCart cart = foodCartRepository.findByCustomer_Customerid(customerId)
                .orElseGet(() -> createCartForCustomer(customerId));
        cart.getItemList().clear();
        foodCartRepository.save(cart);
    }
 
    @Override
    public List<Item> getItemsInCart(long customerId) {
        FoodCart cart = foodCartRepository.findByCustomer_Customerid(customerId)
                .orElseGet(() -> createCartForCustomer(customerId));
        return cart.getItemList();
    }
}
 