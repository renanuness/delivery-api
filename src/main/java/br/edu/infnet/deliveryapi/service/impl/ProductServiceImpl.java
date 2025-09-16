package br.edu.infnet.deliveryapi.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.edu.infnet.deliveryapi.domain.Product;
import br.edu.infnet.deliveryapi.repository.ProductRepository;
import br.edu.infnet.deliveryapi.service.ProductService;
import br.edu.infnet.deliveryapi.service.dto.ProductDTO;

@Service
public class ProductServiceImpl implements ProductService {
	
	@Autowired
	private final ProductRepository productRepository;
	
	public ProductServiceImpl(ProductRepository productRepository) {
		this.productRepository = productRepository;
	}
	
	@Override
	public List<ProductDTO> getProducts() {
		var products = productRepository.findAll();
		List<ProductDTO> dtos = new ArrayList<>();
        
        for (Product product : products) {
            dtos.add(mapToDTO(product));
        }
        
        return dtos;
	}
   
	private ProductDTO mapToDTO(Product product) {
        ProductDTO dto = new ProductDTO();
        dto.id = product.getId();
        dto.name = product.getName();
        dto.description = product.getDescription();
        dto.price = product.getPrice();
        dto.stockQuantity = product.getStockQuantity();
        return dto;
    }
}
