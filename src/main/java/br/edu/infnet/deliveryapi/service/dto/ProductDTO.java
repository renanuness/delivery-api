package br.edu.infnet.deliveryapi.service.dto;

import java.math.BigDecimal;

public class ProductDTO {
	public Long id;
	public String name;
    public String description;
    public BigDecimal price;
    public Integer stockQuantity;
}
