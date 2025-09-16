package br.edu.infnet.deliveryapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.edu.infnet.deliveryapi.domain.Product;
import br.edu.infnet.deliveryapi.domain.User;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long>{

}
