package com.mphasis.ebookstoreapp.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mphasis.ebookstoreapp.entity.Book;

public interface bookrepository extends JpaRepository<Book,Integer>{
	
	List<Book> findByBookTitle(String title);
	List<Book> findByBookPublisherContaining(String publisher);
	List<Book> findByBookYear(int year);
}
