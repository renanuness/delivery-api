package br.edu.infnet.deliveryapi.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.edu.infnet.deliveryapi.repository.UserRepository;
import br.edu.infnet.deliveryapi.service.UserService;
import br.edu.infnet.deliveryapi.service.dto.LoginRequestDTO;
import br.edu.infnet.deliveryapi.service.dto.LoginResponseDTO;

@Service
public class UserServiceImpl implements UserService{

	@Autowired
	private final UserRepository userRepository;
	
	public UserServiceImpl(UserRepository userRepository) {
		this.userRepository = userRepository;
	}
	
	public LoginResponseDTO login(LoginRequestDTO login) {
		var result = userRepository.findOptionalByEmail(login.email);
		
		if(result == null) {
			return null;
		}
		var user = result.get();
		if(user.comparePassword(login.password)) {
			return LoginResponseDTO.SuccessLogin("idusuario");
		}
		
		return null;
	}
	
	
}