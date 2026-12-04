package com.food.dto.ai;

import com.food.enums.FoodType;

public record FoodSearchCriteria (
	
	FoodType foodType,
	String city,
	Double maxCost,
	Double minCost,
	Integer minQuantity,
	Double radiusKm,
	Boolean lowBudget,
	Boolean nearBy
	
	) {
	
}
