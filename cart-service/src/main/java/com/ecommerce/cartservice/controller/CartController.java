package com.ecommerce.cartservice.controller;

import com.ecommerce.cartservice.dto.CartDto;
import com.ecommerce.cartservice.dto.ProductDto;
import com.ecommerce.cartservice.entity.Cart;
import com.ecommerce.cartservice.repository.CartRepository;
import com.ecommerce.cartservice.service.ProductClient;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import com.ecommerce.cartservice.service.CartService;


@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:8080")
public class CartController {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private ProductClient productClient;

    @Autowired
    private CartService cartService;

    
    @PostMapping("/add/addToCart")  
    public ResponseEntity<Cart> addToCart(@RequestParam Long userId,
                                          @RequestParam Long productId
                                        ) {
        // Check if the product is already in the cart for the given user
        Optional<Cart> existingCart = cartRepository.findByUserIdAndProductId(userId, productId);

        if (existingCart.isPresent()) {
            // If the product already exists in the cart, return a message indicating it's updated
            Cart updatedCart = existingCart.get();
            // Here you can update the quantity if needed, for now, we just return a message
        
            return ResponseEntity.status(HttpStatus.OK).body(updatedCart);
       
        } else  {

        Cart newCart = new Cart();
        newCart.setUserId(userId); 
        newCart.setProductId(productId); 
         newCart.setQuantity(1);
        Cart created = cartRepository.save(newCart);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);

        }
    }

    @GetMapping("/findCartByCartId/{cartId}")
    public ResponseEntity<Cart> findCartByCartId(@PathVariable Long cartId) {
        return cartRepository.findById(cartId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    @GetMapping("/findAllCartOfSpecificUser/{userId}")
    public ResponseEntity<List<CartDto>> findAllCartOfSpecificUser(@PathVariable Long userId) {
        List<Cart> carts = cartRepository.findByUserId(userId);
     
        List<CartDto> result = carts.stream().map(cart -> {
            ProductDto product = productClient.getProductById(cart.getProductId());
            CartDto dto = new CartDto();
            dto.setId(cart.getId());
            dto.setUserId(cart.getUserId());
            dto.setProductId(cart.getProductId());
            dto.setQuantity(cart.getQuantity());
            if (product != null) {
                dto.setProductName(product.getProductName());
                dto.setShortDescription(product.getShortDescription());
                dto.setBrand(product.getBrand());
                dto.setMaterial(product.getMaterial());
                dto.setBasePrice(product.getBasePrice());
                dto.setIsReturnable(product.getIsReturnable());
                dto.setReturnPolicy(product.getReturnPolicy());
                dto.setLongDescription(product.getLongDescription());
                dto.setImageUrl(product.getImageUrl());
            }
            return dto;
        }).toList();
        return ResponseEntity.ok(result);
    }



    @PutMapping("/updateCart/{cartId}")
    public ResponseEntity<Cart> updateCart(@PathVariable Long cartId, @Valid @RequestBody Cart cart) {
        return cartRepository.findById(cartId)
                .map(existingCart -> {
                    existingCart.setUserId(cart.getUserId());
                    existingCart.setProductId(cart.getProductId());
                    existingCart.setQuantity(cart.getQuantity());
                    Cart updated = cartRepository.save(existingCart);
                    return ResponseEntity.ok(updated);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/deleteCartByCartId/{cartId}")
    public ResponseEntity<Void> deleteCartByCartId(@PathVariable Long cartId) {
        if (cartRepository.existsById(cartId)) {
            cartRepository.deleteById(cartId);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

 @GetMapping("/totalNumberOfAllCartOfSpecificUser/{userId}")
    public int totalNumberOfAllCartOfSpecificUser(@PathVariable Long userId) {
        List<Cart> carts = cartRepository.findByUserId(userId);
     
        return carts.size();
    } 


      // Update Cart Quantity
      @PutMapping("/updateCartQuantity/{cartId}")
      public ResponseEntity<Cart> updateCartQuantity(@PathVariable Long cartId, @RequestParam int quantity) {
          Cart updatedCart = cartService.updateCartQuantity(cartId, quantity);
  
          if (updatedCart != null) {
              return ResponseEntity.ok(updatedCart);
          } else {
              return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
          }
      }
   

}  
