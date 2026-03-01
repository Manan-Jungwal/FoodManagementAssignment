package com.capg.food.service.impl;

import com.capg.food.dao.CategoryDAO;
import com.capg.food.dao.FoodItemDAO;
import com.capg.food.entity.Category;
import com.capg.food.entity.FoodItem;
import com.capg.food.service.FoodService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class FoodServiceImpl implements FoodService {

	@Autowired
    private FoodItemDAO foodItemDAO;

	@Autowired
    private CategoryDAO categoryDAO;

    @Override
    public void addFoodItem(Long categoryId, String name, double price) {

        Category category = categoryDAO.findById(categoryId);

        if (category == null) {
            System.out.println("Category Not Found");
            return;
        }

        FoodItem item = new FoodItem(name, price, category);
        foodItemDAO.save(item);

        System.out.println("Food Item Added Successfully");
    }

    @Override
    public List<FoodItem> getItemsByCategory(Long categoryId) {
        return foodItemDAO.findByCategory(categoryId);
    }

    @Override
    public void removeFoodItem(Long itemId) {
        foodItemDAO.delete(itemId);
        System.out.println("Food Item Deleted Successfully");
    }
}