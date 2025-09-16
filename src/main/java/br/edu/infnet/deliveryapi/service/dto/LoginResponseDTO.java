package br.edu.infnet.deliveryapi.service.dto;


public class LoginResponseDTO{
	boolean result;
	String token;
	
	public LoginResponseDTO(boolean result, String token) {
		this.result = result;
		this.token = token;
	}
	
	public boolean getResult() {
		return result;
	}
	
	public static LoginResponseDTO SuccessLogin(String id) {
		return new LoginResponseDTO(true, id);
	}
	
	public static LoginResponseDTO FailLogin() {
		return new LoginResponseDTO(false, "");
	}
}
