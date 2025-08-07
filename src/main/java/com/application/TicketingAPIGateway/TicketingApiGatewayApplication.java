package com.application.TicketingAPIGateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class TicketingApiGatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(TicketingApiGatewayApplication.class, args);
	}

}
