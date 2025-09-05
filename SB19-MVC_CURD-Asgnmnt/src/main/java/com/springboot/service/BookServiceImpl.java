package com.springboot.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.springboot.entity.Book;
import com.springboot.entity.BookRepository;

@Service
public class BookServiceImpl implements BookService{
	
	private BookRepository bookRepo;
	
	public BookServiceImpl(BookRepository bookRepo) {
		super();
		this.bookRepo = bookRepo;
	}

	@Override
	public boolean saveBook(Book book) {
		
		Book save = bookRepo.save(book);		
		return save.getBookId()!=null;

	}

	@Override
	public List<Book> BookDetails() {
		List<Book> books = bookRepo.findByIsDeleted(false);
		return books;
	}

	@Override
	public Optional<Book> GetBooks(Integer bookId) {
		Optional<Book> bookone = bookRepo.findById(bookId);
		return bookone;
	}

}
