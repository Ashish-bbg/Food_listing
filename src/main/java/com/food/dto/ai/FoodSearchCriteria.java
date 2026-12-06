package com.food.dto.ai;

import com.food.enums.FoodType;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

public record FoodSearchCriteria (
	
	FoodType foodType,
	
	@Size(max = 100, message = "City name cannot exceed 100 characters")
	String city,
	
	@DecimalMin(value = "0.0", inclusive = false,
				message = "Maximum cost must be greater than zero")
	Double maxCost,
	
	@DecimalMin(value = "0.0", inclusive = false, 
				message = "Maximum cost must be greater than zero")
	Double minCost,
	
	@Min(value = 1, message = "Minimum quantity must be at least 1")
	Integer minQuantity,
	
	@DecimalMin(value = "0.0", inclusive = false,
				message ="Radius must be greater than zero")
	@DecimalMax(value = "100.0", message="Radius cannot exceed 100 km")
	Double radiusKm,
	
	Boolean lowBudget,
	
	Boolean nearby
	
	) {
	
}
