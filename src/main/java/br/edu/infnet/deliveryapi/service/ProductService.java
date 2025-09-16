package br.edu.infnet.deliveryapi.service;

import java.util.List;

import br.edu.infnet.deliveryapi.service.dto.ProductDTO;

public interface ProductService {
	List<ProductDTO> getProducts();
}
