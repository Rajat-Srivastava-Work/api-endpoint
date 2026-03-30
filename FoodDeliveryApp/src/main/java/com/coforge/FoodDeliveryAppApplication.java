package com.coforge;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.coforge.repository")
@EntityScan(basePackages = "com.coforge.entities")
public class FoodDeliveryAppApplication {

	private static final Logger LOGGER = LoggerFactory.getLogger(FoodDeliveryAppApplication.class);

	public static void main(String[] args) {
		LOGGER.info("Starting FoodDeliveryApp");
		SpringApplication.run(FoodDeliveryAppApplication.class, args);
		LOGGER.info("FoodDeliveryApp started successfully");
	}
}
