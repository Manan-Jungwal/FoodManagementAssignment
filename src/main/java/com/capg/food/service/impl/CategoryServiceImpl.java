package com.capg.food.service.impl;

import com.capg.food.dao.CategoryDAO;
import com.capg.food.entity.Category;
import com.capg.food.service.CategoryService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CategoryServiceImpl implements CategoryService {

	@Autowired
    private CategoryDAO categoryDAO;

    @Override
    public void addCategory(String name, String description) {
        Category category = new Category(name, description);
        categoryDAO.save(category);
        System.out.println("Category Added Successfully");
    }

    @Override
    public List<Category> viewAllCategories() {
        return categoryDAO.findAll();
    }

    @Override
    public void deleteCategory(Long id) {
        categoryDAO.delete(id);
        System.out.println("Category Deleted Successfully");
    }
}