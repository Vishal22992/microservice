package com.mphasis.ebookstoreapp.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mphasis.ebookstoreapp.entity.Book;
import com.mphasis.ebookstoreapp.service.bookservice;

@RestController
@RefreshScope
@RequestMapping("/books")
public class bookcontroller {
	public static final Logger log = LoggerFactory.getLogger(bookcontroller.class) ;

	@Autowired
	private bookservice bookService;
	
	@PostMapping
	public Book addBook(@RequestBody Book book) {
		return bookService.saveBook(book);
	}
	
	@PutMapping
	public Book updateBook(@RequestBody Book book) {
		return bookService.upadateBook(book);
	}
	
	@GetMapping
	public List<Book> getAllBooks(){
		return bookService.getAllBooks();
	}
	
	@GetMapping("/{book_id}")
	public Book getBookById(@PathVariable int book_id) {
    	log.debug("inside the method with id "+book_id);
    	Book book = bookService.getBookById(book_id);
    	
    	return book;
//		return bookService.getBookById(book_id);
	}
	
	@DeleteMapping("/{book_id}")
	public String deleteBook(@PathVariable int book_id) {
		bookService.deleteBook(book_id);
		return "Book with ID "+book_id+" is deleted";
	}
	
	@GetMapping("/title/{book_title}")
	public List<Book> getBookByTitle(@PathVariable String book_title) {
		return bookService.getBooksByTitle(book_title);
	}
	
	@GetMapping("/title/{book_publisher}")
	public List<Book> getBookByPublisher(@PathVariable String book_publisher) {
		return bookService.getBooksByPublisher(book_publisher);
	}
	
	@GetMapping("/title/{book_year}")
	public List<Book> getBookByYear(@PathVariable int book_year) {
		return bookService.getBooksByYear(book_year);
	}
}
