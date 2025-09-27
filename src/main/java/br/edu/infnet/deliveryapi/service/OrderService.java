package br.edu.infnet.deliveryapi.service;



import br.edu.infnet.deliveryapi.service.dto.CreateOrderDTO;

public interface OrderService {
	void finishOrder(long userId, CreateOrderDTO order);
}
