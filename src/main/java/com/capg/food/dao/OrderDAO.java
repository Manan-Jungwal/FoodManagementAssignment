package com.capg.food.dao;

import com.capg.food.entity.FoodOrder;

public interface OrderDAO {

    void save(FoodOrder order);

    FoodOrder findById(Long id);
}