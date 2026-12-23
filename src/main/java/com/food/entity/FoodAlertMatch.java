package com.food.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
		name = "food_alert_matches",
		uniqueConstraints = {
				@UniqueConstraint(
						name = "uk_alert_food_listing",
						columnNames = {"alert_id", "food_listing_id"}
						)
		}
		)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FoodAlertMatch {
	
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name="alert_id", nullable=false)
	private FoodAlert foodAlert;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "food_listing_id", nullable = false)
	private FoodListing foodListing;
	
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "notification_id")
	private FoodNotification notification;
	
	@Column(nullable = false, updatable = false)
	private LocalDateTime matchedAt;
	
	private LocalDateTime viewedAt;
	
	@PrePersist
	public void prePersist() {
		this.matchedAt = LocalDateTime.now();
	}
	
}
