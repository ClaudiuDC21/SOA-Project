package com.soa.cars;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = {"com.soa.cars.repo", "com.soa.user.repo"})
@EntityScan(basePackages = {"com.soa.cars.entity", "com.soa.user.entity"})
@ComponentScan(basePackages = {"com.soa.user", "com.soa.cars"})
public class CarsApplication {

	public static void main(String[] args) {
		SpringApplication.run(CarsApplication.class, args);
	}

}
