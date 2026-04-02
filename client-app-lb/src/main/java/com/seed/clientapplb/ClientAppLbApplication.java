package com.seed.clientapplb;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class ClientAppLbApplication {

	public static void main(String[] args) {
		SpringApplication.run(ClientAppLbApplication.class, args);
	}
}