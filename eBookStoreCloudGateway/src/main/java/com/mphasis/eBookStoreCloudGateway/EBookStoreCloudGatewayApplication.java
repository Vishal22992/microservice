package com.mphasis.eBookStoreCloudGateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class EBookStoreCloudGatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(EBookStoreCloudGatewayApplication.class, args);
	}

}
