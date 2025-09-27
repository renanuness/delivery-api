package br.edu.infnet.deliveryapi.service.dto;

public class UserDTO {
	public UserDTO(Long id, String email, String name) {
		this.id = id;
		this.email = email;
		this.name = name;
	}
	public long id;
	public String email;
	public String name;
}
