package com.food.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@ConfigurationProperties(prefix = "foodshare.ai.defaults")
public class FoodAiProperties {

	private Double cheapMaxCost;
	
	private Double nearbyRadiusKm;
}
