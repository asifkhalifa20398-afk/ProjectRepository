package com.ecommerce.app.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import jakarta.servlet.http.HttpServletRequest;

@ControllerAdvice
public class RestExceptionHandler {
	
	@ExceptionHandler(EmailIdNotFoundException.class)
	public ResponseEntity<ResponseError> EmailIdNotFoundExceptionHandler
	                                     (EmailIdNotFoundException e,
	                                    	HttpServletRequest request){
		
		ResponseError error=new ResponseError(HttpStatus.BAD_REQUEST.value(),e.getMessage());
		
		return new ResponseEntity<ResponseError>(error,HttpStatus.NOT_FOUND);
	}	
}