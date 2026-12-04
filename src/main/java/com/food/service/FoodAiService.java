package com.food.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.stereotype.Service;

import com.food.config.FoodAiProperties;
import com.food.dto.ai.FoodSearchCriteria;

@Service
public class FoodAiService {
	
	private final ChatClient chatClient;
	
	private final FoodAiProperties foodAiProperties;

	public FoodAiService(ChatModel chatModel, FoodAiProperties foodAiProperties) {
		this.chatClient = ChatClient.create(chatModel);
		this.foodAiProperties = foodAiProperties;
	}
	
	public FoodSearchCriteria extractSearchCriteria(String userMessage) {
		
		FoodSearchCriteria criteria = chatClient.prompt()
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
		
		Double maxCost = criteria.maxCost();
		Double radiusKm = criteria.radiusKm();
		
		if(Boolean.TRUE.equals(criteria.lowBudget()) && criteria.maxCost() == null) {
				maxCost = foodAiProperties.getCheapMaxCost();
					
		}
		
		if(Boolean.TRUE.equals(criteria.nearBy()) && criteria.radiusKm() == null) {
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
				criteria.nearBy()
				);
	}
	
}
