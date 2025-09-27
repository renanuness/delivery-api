package br.edu.infnet.deliveryapi.service;

import br.edu.infnet.deliveryapi.service.dto.CreditCardDTO;
import br.edu.infnet.deliveryapi.service.dto.LoginRequestDTO;

import java.util.List;

import br.edu.infnet.deliveryapi.domain.Address;
import br.edu.infnet.deliveryapi.domain.CreditCard;
import br.edu.infnet.deliveryapi.domain.User;
public interface UserService {
	User login(LoginRequestDTO login);
	List<Address> getUserAddresses(long id);
	void addAddress(long userId, String completeAddress);
	List<CreditCard> getCreditCards(long id);
	void addCreditCard(long userId, CreditCardDTO model);
}
