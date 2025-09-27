package br.edu.infnet.deliveryapi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

import br.edu.infnet.deliveryapi.domain.Address;
import br.edu.infnet.deliveryapi.domain.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long>{
	@Query("select u from User u where u.id = ?1")
    User getById(long id);
	
	
	@Query("select u from User u where u.email = ?1")
    User findByEmail(String email);
	
	@Query("select a from Address a WHERE a.user.id = ?1")
	List<Address> getUserAddresses(long id);
	
	@Modifying
	@Query(value = "insert into Address (user.id, completeAddress) VALUES(?1, ?2)", nativeQuery = true)
	void addAddress(long userId, String completeAddress);
}
