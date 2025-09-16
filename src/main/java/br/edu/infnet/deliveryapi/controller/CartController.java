package br.edu.infnet.deliveryapi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import br.edu.infnet.deliveryapi.domain.Cart;
import br.edu.infnet.deliveryapi.service.CartService;
import br.edu.infnet.deliveryapi.service.dto.CartDTO;

@Controller
@RequestMapping("/cart")
public class CartController {
	   @Autowired
	    private CartService cartService;
	    
	    @PostMapping("/{userId}/items")
	    public ResponseEntity<String> addItemToCart(
	            @PathVariable Long userId,
	            @RequestParam Long productId,
	            @RequestParam(defaultValue = "1") Integer quantity) {
	        
	        try {
	            cartService.addItemToCart(productId, userId, quantity);
	            return ResponseEntity.ok("Item adicionado ao carrinho");
	        } catch (RuntimeException e) {
	            return ResponseEntity.badRequest().body(e.getMessage());
	        }
	    }
	    
	    @GetMapping("/{userId}")
	    public ResponseEntity<CartDTO> getCart(@PathVariable Long userId) {
	        try {
	            CartDTO cart = cartService.getCartByUserId(userId);
	            return ResponseEntity.ok(cart);
	        } catch (RuntimeException e) {
	            return ResponseEntity.notFound().build();
	        }
	    }
	    
	    @DeleteMapping("/{userId}/items/{productId}")
	    public ResponseEntity<String> removeItemFromCart(
	            @PathVariable Long userId,
	            @PathVariable Long productId) {
	        
	        try {
	            cartService.removeItemFromCart(productId, userId);
	            return ResponseEntity.ok("Item removido do carrinho");
	        } catch (RuntimeException e) {
	            return ResponseEntity.badRequest().body(e.getMessage());
	        }
	    }
}
