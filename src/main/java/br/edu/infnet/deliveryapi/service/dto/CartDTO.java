package br.edu.infnet.deliveryapi.service.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public class CartDTO {
    private Long id;
    private Long userId;
    private String username;
    private LocalDateTime createdDate;
    private List<CartItemDTO> items;
    private Map<String, Object> summary;
    private BigDecimal totalAmount;
    private Integer totalItems;
    
    // Construtores
    public CartDTO() {}
    
    public CartDTO(Long id, Long userId, String username, LocalDateTime createdDate, 
                  List<CartItemDTO> items, BigDecimal totalAmount, Integer totalItems) {
        this.id = id;
        this.userId = userId;
        this.username = username;
        this.createdDate = createdDate;
        this.items = items;
        this.totalAmount = totalAmount;
        this.totalItems = totalItems;
    }
        public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    
    public LocalDateTime getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDateTime createdDate) { this.createdDate = createdDate; }
    
    public List<CartItemDTO> getItems() { return items; }
    public void setItems(List<CartItemDTO> items) { this.items = items; }
    
    public Map<String, Object> getSummary() { return summary; }
    public void setSummary(Map<String, Object> summary) { this.summary = summary; }
    
    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }
    
    public Integer getTotalItems() { return totalItems; }
    public void setTotalItems(Integer totalItems) { this.totalItems = totalItems; }
}