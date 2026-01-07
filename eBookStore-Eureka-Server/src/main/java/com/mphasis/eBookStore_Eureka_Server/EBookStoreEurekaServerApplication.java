package com.mphasis.eBookStore_Eureka_Server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class EBookStoreEurekaServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(EBookStoreEurekaServerApplication.class, args);
	}

}
