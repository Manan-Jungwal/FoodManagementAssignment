package com.capg.food.service;

import com.capg.food.entity.FoodItem;
import java.util.List;

public interface FoodService {

    void addFoodItem(Long categoryId, String name, double price);

    List<FoodItem> getItemsByCategory(Long categoryId);

    void removeFoodItem(Long itemId);
}