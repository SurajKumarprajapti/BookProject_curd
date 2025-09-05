package com.springboot.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.springboot.entity.Book;
import com.springboot.service.BookService;

@Controller
public class BookController {
	
	//Controller have CRUD Operations
	
	private BookService service;

	public BookController(BookService service) {
		super();
		this.service = service;
	}
	
	@GetMapping("/index")
	public ModelAndView home() {
		ModelAndView mav=new ModelAndView();
		mav.addObject("book", new Book());
		mav.setViewName("index");
		return mav;
	}
	
	@PostMapping("/save")
	public ModelAndView SaveDetails(Book book) {
		book.setIsDeleted(false);
		boolean saveBook = service.saveBook(book);		
		ModelAndView mav=new ModelAndView();
		if(saveBook) {
			mav.addObject("smsg", "Book details has been saved successfully.");
		}
		else {
			mav.addObject("emsg", "Book details failed to save book details.");
		}
		mav.setViewName("index");
		return mav;
	}
	
	@GetMapping("/home")
	public ModelAndView BookDetails(Book book) {
	
		ModelAndView mav=new ModelAndView();
		List<Book> books = service.BookDetails();
		mav.addObject("books", books);
		mav.setViewName("home");
		return mav;
	}
	
	@GetMapping("/update")
	public ModelAndView UpdateBooK(@RequestParam Integer bookId) {
		ModelAndView mav=new ModelAndView();
		Optional<Book> objbook = service.GetBooks(bookId);
		if (objbook.isPresent()) {
	        mav.addObject("book", objbook.get());
	    } else {
	        mav.addObject("book", new Book()); 
	    }

		mav.setViewName("index");
		return mav;
	}
	
	@GetMapping("/delete")
	public ModelAndView DeleteBooK(@RequestParam Integer bookId) {
		ModelAndView mav=new ModelAndView();
		Optional<Book> objbook = service.GetBooks(bookId);
		if (objbook.isPresent()) {
			Book book= new Book();
			book.setBookId(objbook.get().getBookId());
			book.setBookName(objbook.get().getBookName());
			book.setBookPrice(objbook.get().getBookPrice());
			book.setBookAuthor(objbook.get().getBookAuthor());
			book.setIsDeleted(true);
			service.saveBook(book);

	    } 
		 return new ModelAndView("redirect:/home");
	}
	
	@GetMapping("/direct")
	@ResponseBody
	public String DirectMsg() {
		String msg="Welcome to direct massage by using responsebody";
		return msg;
	}
	
	@GetMapping("/demo1")
	public String ArrMassge(Model model) {
		model.addAttribute("msg", "Array Exception check");
		int a[] = { 1, 2, 3 };
        // accessing the negative index of array
        System.out.println(a[-2]);
		return "demo";
	}
}
