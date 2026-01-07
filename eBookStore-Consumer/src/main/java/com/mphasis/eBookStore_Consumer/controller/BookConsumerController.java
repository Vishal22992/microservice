package com.mphasis.eBookStore_Consumer.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mphasis.eBookStore_Consumer.service.BookConsumerService;

@RestController
public class BookConsumerController {

    private final BookConsumerService bookConsumerService;

    public BookConsumerController(BookConsumerService bookConsumerService) {
        this.bookConsumerService = bookConsumerService;
    }

    @GetMapping("/get-books/{id}")
    public ResponseEntity<String> getBook(@PathVariable("id") Long id) {
        String bookDetails = bookConsumerService.getBookDetails(id);
        return ResponseEntity.ok(bookDetails);
    }
}