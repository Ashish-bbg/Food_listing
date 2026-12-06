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
import com.food.exception.LocationArgumentException;
import com.food.service.FoodAiService;
import com.food.service.FoodListingService;
import com.food.validation.FoodLocationValidation;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/ai")
@RequiredArgsConstructor
public class FoodAiController {
	
	private final FoodAiService foodAiService;
	
	private final FoodListingService foodListingService;
	
	private final FoodLocationValidation foodLocationValidation;
	
	@PostMapping("/search")
	public ResponseEntity<Page<FoodListingResponse>> searchFood(
			@Valid @RequestBody FoodAiSearchRequest request,
			@PageableDefault(page=0, size=10, sort="createdAt", direction=Sort.Direction.DESC)
			Pageable pageable ) {
		
		// getting criteria from AI
		FoodSearchCriteria foodSearchCriteria =
				foodAiService.extractSearchCriteria(request.message());
		
		foodLocationValidation.validateLocation(request.latitude(), request.longitude(), foodSearchCriteria.radiusKm());
		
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
			@Valid @RequestBody FoodAiSearchRequest request)
			{
		
		// getting criteria from AI
		FoodSearchCriteria foodSearchCriteria =
				foodAiService.extractSearchCriteria(request.message());
				
		foodLocationValidation.validateLocation(request.latitude(), request.longitude(), foodSearchCriteria.radiusKm());
		
		return ResponseEntity.ok(foodSearchCriteria);
	}

}
