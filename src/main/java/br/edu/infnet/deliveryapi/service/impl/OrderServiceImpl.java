package br.edu.infnet.deliveryapi.service.impl;

import java.util.UUID;

import org.springframework.stereotype.Service;

import br.edu.infnet.deliveryapi.service.OrderService;
import br.edu.infnet.deliveryapi.service.dto.CartDTO;
import br.edu.infnet.deliveryapi.service.dto.FinishOrderDTO;

@Service
public class OrderServiceImpl implements OrderService {

	@Override
	public CartDTO AddProductToCart(UUID productId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public CartDTO GetUserCart() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public CartDTO RemoveProductFromCart(UUID cartProductId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void FinishOrder(FinishOrderDTO order) {
		// TODO Auto-generated method stub

	}

}
