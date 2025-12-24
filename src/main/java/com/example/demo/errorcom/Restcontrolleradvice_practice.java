package com.example.demo.errorcom;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.demo.exceptionspractice.OrderNotFoundException;

@RestControllerAdvice
public class Restcontrolleradvice_practice {
	@ExceptionHandler(OrderNotFoundException.class)
	public ResponseEntity<ErrorResponse> handlemethod(OrderNotFoundException ex) {
		ErrorResponse errors=new ErrorResponse();
		errors.setStatusid(HttpStatus.NOT_FOUND.value());
		errors.setMessage(ex.getMessage());
        errors.setTimestamp(LocalDateTime.now());

        return new ResponseEntity<>(errors, HttpStatus.NOT_FOUND);
    }

}
