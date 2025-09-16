package br.edu.infnet.deliveryapi.service;

import br.edu.infnet.deliveryapi.service.dto.LoginRequestDTO;
import br.edu.infnet.deliveryapi.service.dto.LoginResponseDTO;

public interface UserService {
	LoginResponseDTO login(LoginRequestDTO login);
}
