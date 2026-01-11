package com.soa.soa_project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = {"com.soa.user.repo"})
@EntityScan(basePackages = {"com.soa.user.entity"})
@ComponentScan(basePackages = {"com.soa.user", "com.soa.soa_project"})
public class SoaProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(SoaProjectApplication.class, args);
	}

}
