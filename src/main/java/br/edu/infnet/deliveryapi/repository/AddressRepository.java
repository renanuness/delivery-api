package br.edu.infnet.deliveryapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.infnet.deliveryapi.domain.Address;

public interface AddressRepository extends JpaRepository<Address, Long>{
	
}
