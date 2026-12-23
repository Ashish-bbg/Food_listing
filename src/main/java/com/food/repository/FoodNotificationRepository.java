package com.food.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.food.entity.FoodNotification;

public interface FoodNotificationRepository extends JpaRepository<FoodNotification, UUID>{

}
