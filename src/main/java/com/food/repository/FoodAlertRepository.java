package com.food.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.food.entity.FoodAlert;

public interface FoodAlertRepository extends JpaRepository<FoodAlert, UUID> {

}
