package com.example.microserviceThree;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients(basePackages = "com.example.microserviceThree.Feign")
@SpringBootApplication
public class MicroserviceThreeApplication {

	public static void main(String[] args) {
		SpringApplication.run(MicroserviceThreeApplication.class, args);
	}

}
