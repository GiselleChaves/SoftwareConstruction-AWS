package com.construcaosoftware.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
//import org.springframework.test.context.ActiveProfiles;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.construcaosoftware.demo.repository")
@EntityScan(basePackages = "com.construcaosoftware.demo.entity")
@ComponentScan(basePackages = "com.construcaosoftware.demo")
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

}
