package br.edu.infnet.deliveryapi.service.impl;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.edu.infnet.deliveryapi.domain.Cart;
import br.edu.infnet.deliveryapi.domain.CartItem;
import br.edu.infnet.deliveryapi.domain.Product;
import br.edu.infnet.deliveryapi.domain.User;
import br.edu.infnet.deliveryapi.repository.CartItemRepository;
import br.edu.infnet.deliveryapi.repository.CartRepository;
import br.edu.infnet.deliveryapi.repository.ProductRepository;
import br.edu.infnet.deliveryapi.repository.UserRepository;
import br.edu.infnet.deliveryapi.service.CartService;
import br.edu.infnet.deliveryapi.service.dto.CartDTO;
import br.edu.infnet.deliveryapi.utils.CartMapper;

@Service
public class CartServiceImpl implements CartService{
  	private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    @Autowired
    private CartMapper cartMapper;
    
    public CartServiceImpl(CartRepository cartRepository, 
                          CartItemRepository cartItemRepository, 
                          UserRepository userRepository,
                          ProductRepository productRepository) {
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
    }

	@Override
    public void addItemToCart(Long productId, Long userId, Integer quantity) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("Usuário não encontrado com ID: " + userId));
	        
	   Product product = productRepository.findById(productId)
	            .orElseThrow(() -> new RuntimeException("Produto não encontrado com ID: " + productId));
	        
       if (!product.getIsActive() || product.getStockQuantity() <= 0) {
            throw new RuntimeException("Produto não disponível");
        }
	        
        Cart cart = cartRepository.findByUserId(userId)
            .orElseGet(() -> createNewCart(user));
	        
        Optional<CartItem> existingItem = cart.getItems().stream()
            .filter(item -> item.getProduct().getId().equals(productId))
            .findFirst();
	        
        if (existingItem.isPresent()) {
            CartItem item = existingItem.get();
            item.setQuantity(item.getQuantity() + quantity);
            cartItemRepository.save(item);
        } else {
            CartItem newItem = new CartItem();
            newItem.setCart(cart);
            newItem.setProduct(product);
            newItem.setQuantity(quantity);
            cartItemRepository.save(newItem);
            cart.getItems().add(newItem);
        }
        cartRepository.save(cart);
    }
    
    @Override
    public CartDTO getCartByUserId(Long userId) {
        var cart = cartRepository.findByUserId(userId)
            .orElseThrow(() -> new RuntimeException("Carrinho não encontrado para o usuário: " + userId));
        
        return cartMapper.toDTO(cart);
    }

    @Override
    public void removeItemFromCart(Long productId, Long userId) {
    	 var cart = cartRepository.findByUserId(userId)
    	            .orElseThrow(() -> new RuntimeException("Carrinho não encontrado para o usuário: " + userId));
        
        Optional<CartItem> itemToRemove = cart.getItems().stream()
            .filter(item -> item.getProduct().getId().equals(productId))
            .findFirst();
        
        if (itemToRemove.isPresent()) {
            cart.getItems().remove(itemToRemove.get());
            cartItemRepository.delete(itemToRemove.get());
            cartRepository.save(cart);
        }
    }

    @Override
    public void updateItemQuantity(Long productId, Long userId, Integer newQuantity) {
        if (newQuantity <= 0) {
            removeItemFromCart(productId, userId);
            return;
        }
        
        var cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Carrinho não encontrado para o usuário: " + userId));
        
        cart.getItems().stream()
            .filter(item -> item.getProduct().getId().equals(productId))
            .findFirst()
            .ifPresent(item -> {
                item.setQuantity(newQuantity);
                cartItemRepository.save(item);
            });
    }

    @Override
    public void clearCart(Long userId) {
    	 var cart = cartRepository.findByUserId(userId)
    	            .orElseThrow(() -> new RuntimeException("Carrinho não encontrado para o usuário: " + userId));
        cartItemRepository.deleteAll(cart.getItems());
        cart.getItems().clear();
        cartRepository.save(cart);
    }

    @Override
    public BigDecimal getCartTotal(Long userId) {
    	 var cart = cartRepository.findByUserId(userId)
    	            .orElseThrow(() -> new RuntimeException("Carrinho não encontrado para o usuário: " + userId));
        return cart.getItems().stream()
            .map(item -> item.getProduct().getPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
    
    private Cart createNewCart(User user) {
        Cart newCart = new Cart();
        newCart.setUser(user);
        newCart.setCreatedDate(LocalDateTime.now());
        return cartRepository.save(newCart);
    }
}
//	@Autowired
//	private final CartRepository cartRepository;
//	@Autowired
//	private final CartItemRepository cartItemRepository;
//	private final UserRepository userRepository;
//	
//	public CartServiceImpl(CartRepository cartRepository, CartItemRepository cartItemRepository, UserRepository userRepository) {
//		this.cartRepository = cartRepository;
//		this.cartItemRepository = cartItemRepository;
//		this.userRepository = userRepository;
//	}
//
//	@Override
//	public void AddItemToCart(Long productId, Long userId) {
//		var user = userRepository.findById(userId);
//		if(user.isEmpty()) {
//			return;
//		}
//		
//		var userCart = cartRepository.getUserCart(userId);
//		
//		if(userCart.isEmpty()) {
//			cartRepository.save(new Cart())
//		}
//	}
//
//	@Override
//	public void RemoveItemFromCart(Long productId, Long userId) {
//		// TODO Auto-generated method stub
//		
//	}
//
//	@Override
//	public void CleanCart(Long userId) {
//		// TODO Auto-generated method stub
//		
//	}
//	
//}
