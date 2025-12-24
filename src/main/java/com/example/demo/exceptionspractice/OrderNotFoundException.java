package com.example.demo.exceptionspractice;

public class OrderNotFoundException  extends RuntimeException{
	
	
	public OrderNotFoundException(String message) {
		super(message);
	}
	

}
