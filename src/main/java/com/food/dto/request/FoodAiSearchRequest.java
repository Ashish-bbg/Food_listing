package com.food.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record FoodAiSearchRequest(
		
		@NotBlank(message = "Search message cannot be empty")
		@Size(max = 500, message = "Search message cannot exceed 500 characters")
		String message,
		
		Double latitude,
		Double longitude
		
) {
	
}
