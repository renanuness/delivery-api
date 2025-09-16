package br.edu.infnet.deliveryapi.domain;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "order_item")
public class OrderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;
    
    @Column(name = "product_id", nullable = false)
    private Long productId;
    
    @Column(name = "price", precision = 10, scale = 2, nullable = false)
    private BigDecimal price;
    
    @Column(length = 400)
    private String observations;
    
    // Constructors
    public OrderItem() {}
    
    public OrderItem(Order order, Long productId, BigDecimal price, Integer quantity) {
        this.order = order;
        this.productId = productId;
        this.price = price;
    }
    
    // Helper method to calculate subtotal
    public BigDecimal getSubtotal() {
        return price; // Assuming quantity is handled elsewhere or price is total for the item
    }
    
    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Order getOrder() { return order; }
    public void setOrder(Order order) { this.order = order; }
    
    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }
    
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    
    public String getObservations() { return observations; }
    public void setObservations(String observations) { this.observations = observations; }
}
