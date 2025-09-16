package br.edu.infnet.deliveryapi.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import br.edu.infnet.deliveryapi.domain.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long>{
	
    Optional<User> findOptionalByEmail(String email);
}
