package br.edu.infnet.deliveryapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan("br.edu.infnet.deliveryapi.domain")
@EnableJpaRepositories("br.edu.infnet.deliveryapi.repository")
@ComponentScan(basePackages = "br.edu.infnet.deliveryapi")
public class DeliveryapiApplication {

	public static void main(String[] args) {
		SpringApplication.run(DeliveryapiApplication.class, args);
	}

}
