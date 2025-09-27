package br.edu.infnet.deliveryapi.service.dto;

import br.edu.infnet.deliveryapi.domain.CreditCard;
import br.edu.infnet.deliveryapi.domain.CreditCard.CardType;

public class CreditCardDTO {
	public Long id;
	public String cardNumber;
	public String cardHolderName;
	public Integer expirationMonth;
	public Integer expirationYear;
	public String cvv;
	public CardType cardType;
	public Boolean isDefault;
	
	public CreditCardDTO() {}
	
	public CreditCardDTO(CreditCard obj) {
		this.id = obj.getId();
		this.cardNumber = obj.getCardNumber();
		this.cardHolderName = obj.getCardHolderName();
		this.expirationMonth = obj.getExpirationMonth();
		this.expirationYear = obj.getExpirationYear();
		this.cvv = obj.getCvv();
		this.cardType = obj.getCardType();
		this.isDefault = obj.getIsDefault();
	}
}
