package com.food.restaurant.adapter.model;

import java.util.UUID;

import com.food.restaurant.core.entity.Categories;
import com.food.restaurant.core.entity.Restaurant;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FoodItemDto {
	
	private UUID id;
    private String name;
    private String description;
    private Integer price;
    private Double rating;
    private String imageUrl;
    private Boolean is_active;
    private UUID categoryId;
    private UUID restaurantId;
    
}
