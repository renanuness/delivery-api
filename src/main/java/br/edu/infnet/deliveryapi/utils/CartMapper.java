package br.edu.infnet.deliveryapi.utils;
import org.springframework.stereotype.Component;

import br.edu.infnet.deliveryapi.domain.Cart;
import br.edu.infnet.deliveryapi.domain.CartItem;
import br.edu.infnet.deliveryapi.service.dto.CartDTO;
import br.edu.infnet.deliveryapi.service.dto.CartItemDTO;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class CartMapper {
    
    public CartDTO toDTO(Cart cart) {
        CartDTO dto = new CartDTO();
        dto.setId(cart.getId());
        dto.setUserId(cart.getUser().getId());
        dto.setUsername(cart.getUser().getUsername());
        dto.setCreatedDate(cart.getCreatedDate());
        
        List<CartItemDTO> itemDTOs = cart.getItems().stream()
            .map(this::toItemDTO)
            .collect(Collectors.toList());
        dto.setItems(itemDTOs);
        
        BigDecimal totalAmount = calculateTotalAmount(itemDTOs);
        Integer totalItems = calculateTotalItems(itemDTOs);
        
        dto.setTotalAmount(totalAmount);
        dto.setTotalItems(totalItems);
        
        // Criar mapa de sumário
        Map<String, Object> summary = createSummary(cart, itemDTOs, totalAmount, totalItems);
        dto.setSummary(summary);
        
        return dto;
    }
    
    private CartItemDTO toItemDTO(CartItem item) {
        CartItemDTO dto = new CartItemDTO();
        dto.setId(item.getId());
        dto.setProductId(item.getProduct().getId());
        dto.setProductName(item.getProduct().getName());
        dto.setProductDescription(item.getProduct().getDescription());
        dto.setProductPrice(item.getProduct().getPrice());
        dto.setQuantity(item.getQuantity());
        dto.setSubtotal(item.getProduct().getPrice().multiply(BigDecimal.valueOf(item.getQuantity())));
        dto.setInStock(item.getProduct().getStockQuantity() > 0);
        return dto;
    }
    
    private BigDecimal calculateTotalAmount(List<CartItemDTO> items) {
        return items.stream()
            .map(CartItemDTO::getSubtotal)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
    
    private Integer calculateTotalItems(List<CartItemDTO> items) {
        return items.stream()
            .mapToInt(CartItemDTO::getQuantity)
            .sum();
    }
    
    private Map<String, Object> createSummary(Cart cart, List<CartItemDTO> items, 
                                             BigDecimal totalAmount, Integer totalItems) {
        Map<String, Object> summary = new HashMap<>();
        
        summary.put("cartId", cart.getId());
        summary.put("userId", cart.getUser().getId());
        summary.put("username", cart.getUser().getUsername());
        summary.put("createdDate", cart.getCreatedDate());
        summary.put("totalAmount", totalAmount);
        summary.put("totalItems", totalItems);
        summary.put("itemsCount", items.size());
        
        long availableItems = items.stream()
            .filter(CartItemDTO::getInStock)
            .count();
        summary.put("availableItems", availableItems);
        summary.put("outOfStockItems", items.size() - availableItems);

        List<String> categories = items.stream()
            .map(item -> item.getProductName() + " (" + item.getQuantity() + ")")
            .collect(Collectors.toList());
        summary.put("products", categories);
        
        return summary;
    }
    
    public List<CartDTO> toDTOList(List<Cart> carts) {
        return carts.stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
    }
}