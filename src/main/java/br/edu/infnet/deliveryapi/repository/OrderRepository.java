package br.edu.infnet.deliveryapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.infnet.deliveryapi.domain.Order;

public interface OrderRepository extends JpaRepository<Order, Long>{
	
}
