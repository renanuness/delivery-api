package br.edu.infnet.deliveryapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.edu.infnet.deliveryapi.domain.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long>{

}
