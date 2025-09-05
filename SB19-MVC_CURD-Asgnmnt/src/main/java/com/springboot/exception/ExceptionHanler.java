package com.springboot.exception;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ExceptionHanler{
	
	@ExceptionHandler(value = Exception.class)
	public String HandleException(Exception e) {
		System.out.println(e.getMessage());
		return "error";		
	}

}
