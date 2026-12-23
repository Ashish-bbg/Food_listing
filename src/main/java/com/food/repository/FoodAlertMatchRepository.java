package com.food.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.food.entity.FoodAlertMatch;

public interface FoodAlertMatchRepository extends JpaRepository<FoodAlertMatch, UUID>{

}
