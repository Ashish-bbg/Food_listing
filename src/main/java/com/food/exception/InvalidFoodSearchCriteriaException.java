package com.food.exception;

public class InvalidFoodSearchCriteriaException extends RuntimeException{

	private static final long serialVersionUID = 1L;
	
	public InvalidFoodSearchCriteriaException(String message) {
		super(message);
	}

}
