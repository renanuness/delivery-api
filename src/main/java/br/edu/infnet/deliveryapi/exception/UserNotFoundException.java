package br.edu.infnet.deliveryapi.exception;

import org.springframework.http.HttpStatus;

public class UserNotFoundException extends CustomException {
	private static final long serialVersionUID = 1L;

	public UserNotFoundException() {
		super("Usuário não encontrado", HttpStatus.NOT_FOUND);
	}
	
}
