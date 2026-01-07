package com.mphasis.eBookStore_Consumer_Fein;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class EBookStoreConsumerFeinApplication {

	public static void main(String[] args) {
		SpringApplication.run(EBookStoreConsumerFeinApplication.class, args);
	}

}
