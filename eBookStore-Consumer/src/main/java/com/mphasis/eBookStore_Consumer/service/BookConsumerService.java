package com.mphasis.eBookStore_Consumer.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class BookConsumerService {

    private final RestTemplate restTemplate;

    public BookConsumerService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String getBookDetails(Long id) {
        // Using Eureka service name instead of hardcoded host
        String url = "http://book-service/books/{id}";
        return restTemplate.getForObject(url, String.class, id);
    }}
