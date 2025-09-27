package br.edu.infnet.deliveryapi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import br.edu.infnet.deliveryapi.domain.CreditCard;

public interface CreditCardRepository extends JpaRepository<CreditCard, Long>{
	@Query("select c from CreditCard as c where c.user.id = ?1")
	List<CreditCard> getByUser(long userId);
}
