package br.edu.infnet.deliveryapi.gateway;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

import br.edu.infnet.deliveryapi.domain.CreditCard;

@Component
public interface PaymentGateway {
	boolean doPayment(CreditCard creditCard, BigDecimal value);
}
