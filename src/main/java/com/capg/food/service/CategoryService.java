package com.capg.food.service;

import com.capg.food.entity.Category;
import java.util.List;

public interface CategoryService {

    void addCategory(String name, String description);

    List<Category> viewAllCategories();

    void deleteCategory(Long id);
}