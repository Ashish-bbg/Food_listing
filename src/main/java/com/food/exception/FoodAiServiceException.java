package com.food.exception;

public class FoodAiServiceException extends RuntimeException{

	private static final long serialVersionUID = 1L;
	
	public FoodAiServiceException(String message) {
		super(message);
	}
	
	public FoodAiServiceException(String message, Throwable cause) {
		super(message, cause);
	}
	
}
