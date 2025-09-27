package br.edu.infnet.deliveryapi.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import br.edu.infnet.deliveryapi.service.ProductService;
import br.edu.infnet.deliveryapi.service.dto.ProductDTO;

@Controller
@RequestMapping("/api/product")
public class ProductController {

	private final ProductService productService;
	
	public ProductController(ProductService productService) {
		this.productService = productService;
	}
	
	@GetMapping("/getAll")
	public ResponseEntity<List<ProductDTO>> get(){
		var products = this.productService.getProducts();
		
		return ResponseEntity.ok().body(products);
	}
}
