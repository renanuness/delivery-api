package br.edu.infnet.deliveryapi.controller;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;

import br.edu.infnet.deliveryapi.domain.Address;
import br.edu.infnet.deliveryapi.service.UserService;
import br.edu.infnet.deliveryapi.service.dto.AddAddressDTO;
import br.edu.infnet.deliveryapi.service.dto.CreditCardDTO;
import br.edu.infnet.deliveryapi.service.dto.LoginRequestDTO;
import br.edu.infnet.deliveryapi.service.dto.UserDTO;

@Controller
@RequestMapping("/api/user")
public class UserController {
	
	private final UserService userService;
	
	public UserController(UserService userService) {
		this.userService = userService;
	}

	@PostMapping("/login")
	public ResponseEntity<UserDTO> login(@RequestBody LoginRequestDTO model) {
		var user = userService.login(model);
		
		var result = new UserDTO(user.getId(), user.getEmail(), user.getName());
		return ResponseEntity.ok().body(result);
	}
	
	@GetMapping("/address")
	public ResponseEntity<List<Address>> getAddresses(@RequestHeader long userId){
		var result = userService.getUserAddresses(userId);
		
		return ResponseEntity.ok(result);
	}
	
	@PostMapping("/address")
	public ResponseEntity<Void> addAddress(@RequestHeader long userId, @RequestBody AddAddressDTO model) throws URISyntaxException{
		userService.addAddress(userId, model.completeAddress);
		
		var uri = new URI("/api/user/address");
		return ResponseEntity.created(uri).build();
	}
	
	@GetMapping("/creditCard")
	public ResponseEntity<List<CreditCardDTO>> getCreditCards(@RequestHeader long userId){
		var creditCards = userService.getCreditCards(userId);
		
		var result = new ArrayList<CreditCardDTO>();
		for(var creditCard : creditCards) {
			result.add(new CreditCardDTO(creditCard));
		}
		
		return ResponseEntity.ok().body(result);
	}
	
	@PostMapping("/creditCard")
	public ResponseEntity<String> addCreditCard(@RequestHeader long userId, @RequestBody CreditCardDTO model) throws URISyntaxException{
		userService.addCreditCard(userId, model);
		
		return ResponseEntity.ok().body("Criado");
	}
}
