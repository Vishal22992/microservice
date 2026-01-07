package com.mphasis.ebookstoreapp.service;

import java.util.List;

import com.mphasis.ebookstoreapp.entity.Book;

public interface bookservice {

	public Book saveBook(Book book);
	public Book upadateBook(Book book);
	public List<Book> getAllBooks();
	public Book getBookById(int id);
	public void deleteBook(int id);
	public List<Book> getBooksByTitle(String title);
	public List<Book> getBooksByPublisher(String publisher);
	public List<Book> getBooksByYear(int year);
}
