package com.ecommerce.cartservice.service;

import com.ecommerce.cartservice.entity.Cart;
import com.ecommerce.cartservice.repository.CartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepository;

    // Method to update cart quantity
    public Cart updateCartQuantity(Long cartId, int quantity) {
        // Find the cart by ID
        Cart cart = cartRepository.findById(cartId).orElse(null);
        
        if (cart != null) {
            // Update the cart's quantity
            cart.setQuantity(quantity);
            return cartRepository.save(cart); // Save the updated cart to the database
        } else {
            return null; // Cart not found
        }
    }
}
