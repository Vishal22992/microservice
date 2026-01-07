package com.mphasis.eBookStore_Consumer_Fein.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mphasis.eBookStore_Consumer_Fein.entity.Book;
import com.mphasis.eBookStore_Consumer_Fein.proxy.BookServiceProxy;

@RestController
@RequestMapping("/get-books")
public class BookConsumerRestController {

	
	@Autowired
    private final BookServiceProxy proxy;

    public BookConsumerRestController(BookServiceProxy proxy) {
        this.proxy = proxy;
    }

    @GetMapping("/{id}")
    public Book getBook(@PathVariable Long id) {
        return proxy.getBookById(id);
    }

    @GetMapping
    public List<Book> getAll() {
        return proxy.getAllBooks();
    }
}
