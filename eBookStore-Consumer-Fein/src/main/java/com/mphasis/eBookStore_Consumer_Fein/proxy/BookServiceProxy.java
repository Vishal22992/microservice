package com.mphasis.eBookStore_Consumer_Fein.proxy;


import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.mphasis.eBookStore_Consumer_Fein.entity.Book;


@FeignClient("book-service")
public interface BookServiceProxy {

	@GetMapping(value="/books/{id}", produces= {MediaType.APPLICATION_JSON_VALUE})
	public Book getBookById(@PathVariable Long id);
	
	@GetMapping(value="/books", produces= {MediaType.APPLICATION_JSON_VALUE})
	public List<Book> getAllBooks();
}




