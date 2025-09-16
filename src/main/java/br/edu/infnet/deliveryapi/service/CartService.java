package br.edu.infnet.deliveryapi.service;

import java.math.BigDecimal;

import br.edu.infnet.deliveryapi.service.dto.CartDTO;

public interface CartService {
    void addItemToCart(Long productId, Long userId, Integer quantity);
    CartDTO getCartByUserId(Long userId);
    void removeItemFromCart(Long productId, Long userId);
    void updateItemQuantity(Long productId, Long userId, Integer newQuantity);
    void clearCart(Long userId);
    BigDecimal getCartTotal(Long userId);
    //Integer getCartItemsCount(Long userId);
}
