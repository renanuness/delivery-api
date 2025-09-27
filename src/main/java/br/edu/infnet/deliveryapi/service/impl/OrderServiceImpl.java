package br.edu.infnet.deliveryapi.service.impl;

import org.springframework.stereotype.Service;

import br.edu.infnet.deliveryapi.domain.Order;
import br.edu.infnet.deliveryapi.domain.Order.OrderStatus;
import br.edu.infnet.deliveryapi.exception.UserNotFoundException;
import br.edu.infnet.deliveryapi.gateway.PaymentGateway;
import br.edu.infnet.deliveryapi.repository.AddressRepository;
import br.edu.infnet.deliveryapi.repository.CartRepository;
import br.edu.infnet.deliveryapi.repository.CreditCardRepository;
import br.edu.infnet.deliveryapi.repository.OrderRepository;
import br.edu.infnet.deliveryapi.repository.UserRepository;
import br.edu.infnet.deliveryapi.service.OrderService;
import br.edu.infnet.deliveryapi.service.dto.CreateOrderDTO;

@Service
public class OrderServiceImpl implements OrderService {
	
	private final PaymentGateway paymentGateway;
	private final OrderRepository orderRepository;
	private final UserRepository userRepository;
	private final CartRepository cartRepostiory;
	private final AddressRepository addressRepository;
	private final CreditCardRepository creditCardRepository;
	
	public OrderServiceImpl(OrderRepository orderRepository, UserRepository userRepository, 
							CartRepository cartRepository, AddressRepository addressRepository, 
							CreditCardRepository creditCardRepositoy, PaymentGateway paymentGateway) {
		this.orderRepository = orderRepository;
		this.userRepository = userRepository;
		this.cartRepostiory = cartRepository;
		this.addressRepository = addressRepository;
		this.creditCardRepository = creditCardRepositoy;
		this.paymentGateway = paymentGateway;
	}
	
	@Override
	public void finishOrder(long userid, CreateOrderDTO orderDTO) {
		var user = userRepository.getById(userid);
		if(user == null) {
			throw new UserNotFoundException();
		}
		
		var cart = cartRepostiory.getReferenceById(orderDTO.cartId);
		
		var address = addressRepository.getReferenceById(orderDTO.addressId);
		
		var creditCard = creditCardRepository.getReferenceById(orderDTO.creditCardId);
		

		var order = Order.createNew(user, address, cart, orderDTO.observations);

		// Call payment gateway		
		var result = paymentGateway.doPayment(creditCard, order.getTotalAmount());
		if(result) {
			order.setStatus(OrderStatus.CONFIRMED);
		}else {
			order.setStatus(OrderStatus.PENDING);
		}
		System.out.println(order.getTotalAmount());
		orderRepository.save(order);
	}

}
