package com.food.dto.request;

public record FoodAiSearchRequest(
		String message,
		Double latitude,
		Double longitude
		
) {
	
}
