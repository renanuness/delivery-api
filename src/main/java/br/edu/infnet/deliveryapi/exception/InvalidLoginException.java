package br.edu.infnet.deliveryapi.exception;

import org.springframework.http.HttpStatus;

public class InvalidLoginException extends CustomException{
	private static final long serialVersionUID = 1L;

	public InvalidLoginException(String message) {
		super(message, HttpStatus.BAD_REQUEST);
	}
}
