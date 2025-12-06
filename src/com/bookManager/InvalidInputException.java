package com.bookManager;

@SuppressWarnings("serial")
public class InvalidInputException extends RuntimeException {

	public InvalidInputException() {
	}
	public InvalidInputException(String msg) {
		super(msg);
	}
	
}
