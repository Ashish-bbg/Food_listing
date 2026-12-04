package com.food.controller;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.food.dto.ai.FoodSearchCriteria;
import com.food.dto.request.FoodAiSearchRequest;
import com.food.dto.response.FoodListingResponse;
import com.food.service.FoodAiService;
import com.food.service.FoodListingService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/ai")
@RequiredArgsConstructor
public class FoodAiController {
	
	private final FoodAiService foodAiService;
	
	private final FoodListingService foodListingService;
	
	@PostMapping("/search")
	public ResponseEntity<Page<FoodListingResponse>> searchFood(
			@RequestBody FoodAiSearchRequest request,
			@PageableDefault(page=0, size=10, sort="createdAt", direction=Sort.Direction.DESC)
			Pageable pageable ) {
		
		// getting criteria from AI
		FoodSearchCriteria foodSearchCriteria =
				foodAiService.extractSearchCriteria(request.message());
		
		Page<FoodListingResponse> results = 
				foodListingService.getAllFoodListing(
				foodSearchCriteria.foodType(),
				foodSearchCriteria.city(),
				foodSearchCriteria.maxCost(),
				foodSearchCriteria.minCost(), 
				foodSearchCriteria.minQuantity(), 
				request.latitude(), 
				request.longitude(), 
				foodSearchCriteria.radiusKm(), 
				pageable
				);
		
		return ResponseEntity.ok(results);
	}
	
	@PostMapping("/testSearch")
	public ResponseEntity<FoodSearchCriteria> searchFood(
			@RequestBody FoodAiSearchRequest request)
			{
		
		// getting criteria from AI
		FoodSearchCriteria foodSearchCriteria =
				foodAiService.extractSearchCriteria(request.message());
		
		return ResponseEntity.ok(foodSearchCriteria);
	}

}
