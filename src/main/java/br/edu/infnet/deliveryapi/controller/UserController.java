package br.edu.infnet.deliveryapi.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import br.edu.infnet.deliveryapi.service.UserService;
import br.edu.infnet.deliveryapi.service.dto.LoginRequestDTO;
import br.edu.infnet.deliveryapi.service.dto.LoginResponseDTO;

@Controller
@RequestMapping("/user")
public class UserController {
	
	private final UserService userService;
	
	public UserController(UserService userService) {
		this.userService = userService;
	}
	
	@PostMapping("/login")
	public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO model) {
		var response = userService.login(model);
		if(response.getResult()) {
			return ResponseEntity.ok().body(response);
		}
		return ResponseEntity.badRequest().body(response); 
	}
}
