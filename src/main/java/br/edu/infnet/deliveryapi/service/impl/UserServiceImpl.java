package br.edu.infnet.deliveryapi.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import br.edu.infnet.deliveryapi.domain.Address;
import br.edu.infnet.deliveryapi.domain.CreditCard;
import br.edu.infnet.deliveryapi.domain.User;
import br.edu.infnet.deliveryapi.domain.CreditCard.CardType;
import br.edu.infnet.deliveryapi.exception.InvalidLoginException;
import br.edu.infnet.deliveryapi.exception.UserNotFoundException;
import br.edu.infnet.deliveryapi.repository.AddressRepository;
import br.edu.infnet.deliveryapi.repository.CreditCardRepository;
import br.edu.infnet.deliveryapi.repository.UserRepository;
import br.edu.infnet.deliveryapi.service.UserService;
import br.edu.infnet.deliveryapi.service.dto.CreditCardDTO;
import br.edu.infnet.deliveryapi.service.dto.LoginRequestDTO;

@Service
public class UserServiceImpl implements UserService{

	private final UserRepository userRepository;
	private final AddressRepository addressRepository;
	private final CreditCardRepository creditCardRepository;
	
	public UserServiceImpl(UserRepository userRepository, AddressRepository addressRepository, CreditCardRepository creditCardRepository) {
		this.userRepository = userRepository;
		this.addressRepository = addressRepository;
		this.creditCardRepository = creditCardRepository;
	}
	
	public User login(LoginRequestDTO login) {
		var user = userRepository.findByEmail(login.email);
		
		if(user == null) {
			throw new InvalidLoginException("Login inválido");
		}
		
		if(!user.comparePassword(login.password)) {
			throw new InvalidLoginException("Login inválido");
		}
		
		return user;
	}
	
	public List<Address> getUserAddresses(long id){
		var addresses = userRepository.getUserAddresses(id);
		
		return addresses;
	}
	
	
	public void addAddress(long userId, String completeAddress) {
		var user = userRepository.getById(userId);
		
		if(user == null) {
			throw new UserNotFoundException();
		}
		var address = new Address(user, completeAddress);
		addressRepository.save(address);
	}

	@Override
	public List<CreditCard> getCreditCards(long id) {
		var creditCards = creditCardRepository.getByUser(id); 
		
		return creditCards;
	}

	@Override
	public void addCreditCard(long userId, CreditCardDTO model) {
		var user = userRepository.getById(userId);
		creditCardRepository.save(new CreditCard(user, model.cardNumber, model.cardHolderName, 
                model.expirationMonth, model.expirationYear, 
                model.cvv, model.cardType));
		
	}
}