package com.food.service;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.stereotype.Service;

import com.food.config.FoodAiProperties;
import com.food.dto.ai.FoodSearchCriteria;
import com.food.exception.FoodAiServiceException;
import com.food.exception.InvalidFoodSearchCriteriaException;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class FoodAiService {
	
	private final ChatClient chatClient;
	
	private final FoodAiProperties foodAiProperties;
	
	private final Validator validator;
	

	public FoodAiService(ChatModel chatModel, FoodAiProperties foodAiProperties, Validator validator) {
		this.chatClient = ChatClient.create(chatModel);
		this.foodAiProperties = foodAiProperties;
		this.validator = validator;
	}
	
	public FoodSearchCriteria extractSearchCriteria(String userMessage) {
		
		FoodSearchCriteria criteria;
		
		try {
			
			criteria = chatClient.prompt()
					.system("""
							
						You are a food search assistant.
	
	                    Your task is to extract food search filters
	                    from the user's message.
	
	                    Rules:
	                    1. foodType must be VEG or NON_VEG.
	                    2. Extract city only if explicitly mentioned.
	                    3. Extract maxCost only if the user mentions
	                       a maximum price or budget.
	                    4. Extract minCost only if explicitly mentioned.
	                    5. Extract minQuantity only if explicitly mentioned.
	                    6. Extract radiusKm only if the user mentions
	                       a distance.
	                    7. If a value is not mentioned, return null.
	                    8. Never invent search criteria.
	                    9. If the user expresses an intention to find cheap,
						   affordable, inexpensive, budget-friendly or low-budget
						   food, treat it as a low-budget search.
						10. Do not assign a maxCost for this intention.
						    Leave maxCost as null unless the user explicitly
						    specifies a price limit.
						    11. If the user expresses an intention to find food nearby,
						    close by, in the vicinity, or near their current location,
						    set nearby to true.
						
						12. If the user explicitly specifies a distance, extract it
						    into radiusKm.
						
						13. Do not invent a radiusKm when the user only says nearby.
						
						14. If nearby intent is not present, return nearby as false
						    or null.
							""")
					
					.user(userMessage)
					.call()
					.entity(FoodSearchCriteria.class);
		} catch(RuntimeException ex) {
			log.error("Failed to get or convert response from Gemini", ex);
			
			throw new FoodAiServiceException(
					"Food search AI service is temporarily unavailable. Please try again later.",
					ex);
		}
		
		if(criteria == null) {
			throw new FoodAiServiceException("Gemini returned an empty response.");
		}
		
		Set<ConstraintViolation<FoodSearchCriteria>> violations = 
				validator.validate(criteria);
		
		if(!violations.isEmpty()) {
			String errors = violations.stream()
		            .map(v -> v.getPropertyPath() + ": " + v.getMessage())
		            .collect(Collectors.joining(", "));

		    throw new InvalidFoodSearchCriteriaException(
		            "Invalid AI search criteria: " + errors
		    );
		}
				
		
		if(criteria.minCost() != null &&
		   criteria.maxCost() != null &&
		   criteria.minCost() > criteria.maxCost()){
			   throw new InvalidFoodSearchCriteriaException("Minimum cost cannot exceed maximum cost");
		   }
		
		Double maxCost = criteria.maxCost();
		Double radiusKm = criteria.radiusKm();
		
		if(Boolean.TRUE.equals(criteria.lowBudget()) && criteria.maxCost() == null) {
				maxCost = foodAiProperties.getCheapMaxCost();
					
		}
		
		if(Boolean.TRUE.equals(criteria.nearby()) && criteria.radiusKm() == null) {
			radiusKm = foodAiProperties.getNearbyRadiusKm();
		}
		
		return new FoodSearchCriteria(
				criteria.foodType(),
				criteria.city(),
				maxCost,
				criteria.minCost(),
				criteria.minQuantity(),
				radiusKm,
				criteria.lowBudget(),
				criteria.nearby()
				);
	}
	
}
