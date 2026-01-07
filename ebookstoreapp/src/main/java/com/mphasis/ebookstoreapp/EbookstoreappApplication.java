package com.mphasis.ebookstoreapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;

import brave.sampler.Sampler;

@SpringBootApplication
@EnableDiscoveryClient
public class EbookstoreappApplication {

	public static void main(String[] args) {
		SpringApplication.run(EbookstoreappApplication.class, args);
	}
	@Bean
	Sampler alwayssampler()
	{
		return Sampler.ALWAYS_SAMPLE;
	}
	}


