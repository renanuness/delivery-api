package br.edu.infnet.deliveryapi.exception;

import org.springframework.http.HttpStatus;

public class CustomException extends RuntimeException{
	public CustomException(String message, HttpStatus status) {
		super(message);
		this.status = status;
	}
	
	
	private static final long serialVersionUID = 1L;
	private HttpStatus status;
	
	public HttpStatus getStatus() {
		return status;
	}
}
