package com.mphasis.ebookstoreapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mphasis.ebookstoreapp.entity.Book;
import com.mphasis.ebookstoreapp.repository.bookrepository;
@Service
public class bookserviceimpl implements bookservice {
@Autowired
private bookrepository repository;

	@Override
	public Book saveBook(Book book) {
		
		return repository.save(book);
	}

	@Override
	public Book upadateBook(Book book) {
		// TODO Auto-generated method stub
		return repository.save(book);
	}

	@Override
	public List<Book> getAllBooks() {
		// TODO Auto-generated method stub
		return repository.findAll();
	}

	@Override
	public Book getBookById(int id) {
		// TODO Auto-generated method stub
		return repository.findById(id).orElse(null);
	}

	@Override
	public void deleteBook(int id) {
		// TODO Auto-generated method stub
		repository.deleteById(id);
	}

	@Override
	public List<Book> getBooksByTitle(String title) {
		// TODO Auto-generated method stub
		return repository.findByBookPublisherContaining(title);
	}

	@Override
	public List<Book> getBooksByPublisher(String publisher) {
		// TODO Auto-generated method stub
		return repository.findByBookPublisherContaining(publisher);
	}

	@Override
	public List<Book> getBooksByYear(int year) {
		// TODO Auto-generated method stub
		return repository.findByBookYear(year);
	}

}
