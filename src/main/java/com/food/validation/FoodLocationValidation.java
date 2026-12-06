package com.food.validation;

import org.springframework.stereotype.Component;

import com.food.exception.LocationArgumentException;

@Component
public class FoodLocationValidation {
	
	public void validateLocation(Double latitude, Double longitude, Double radiusKm) {
		
		if(latitude != null && (latitude < -90 || latitude > 90)) {
			throw new LocationArgumentException("Latitude must be between -90 and 90");
		}
		
		if (longitude != null && (longitude < -180 || longitude > 180)) {
		        throw new LocationArgumentException("Longitude must be between -180 and 180");
		}
		
		if(radiusKm != null && radiusKm <=0) {
			 throw new LocationArgumentException("Radius must be greater than 0");
		}
		
		if(
				(latitude == null && longitude != null) || 
				(longitude == null && latitude != null)) {
			throw new LocationArgumentException("Latitude, longitude must be provided together");
		}
		
		if(radiusKm != null && latitude == null) {
			throw new LocationArgumentException("Location is required for nearby food search");
		}
		 
	}
	
}
