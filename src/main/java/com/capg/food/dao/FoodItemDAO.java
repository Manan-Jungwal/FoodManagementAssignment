package com.capg.food.dao;

import com.capg.food.entity.FoodItem;
import java.util.List;

public interface FoodItemDAO {

    void save(FoodItem item);

    FoodItem findById(Long id);

    List<FoodItem> findByCategory(Long categoryId);

    void delete(Long id);
}