package com.springboot.service;

import java.util.List;
import java.util.Optional;

import com.springboot.entity.Book;

public interface BookService {
	public boolean saveBook(Book book);
	
	public List<Book> BookDetails();
	
	public Optional<Book> GetBooks(Integer bookId);
	
}
