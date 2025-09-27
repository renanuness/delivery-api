package br.edu.infnet.deliveryapi.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;

import br.edu.infnet.deliveryapi.service.OrderService;
import br.edu.infnet.deliveryapi.service.dto.CreateOrderDTO;

@Controller
@RequestMapping("/api/order")
public class OrderController {

	private final OrderService orderService;

	public OrderController(OrderService orderService) {
		this.orderService = orderService;
	}

	@PostMapping()
	public ResponseEntity<String> crateOrder(@RequestHeader long userId, @RequestBody CreateOrderDTO model){
		orderService.finishOrder(userId, model);
		
		return ResponseEntity.ok().body("OK");
	}
}
