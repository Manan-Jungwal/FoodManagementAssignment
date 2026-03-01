package com.capg.food.dao;

import com.capg.food.entity.Category;
import java.util.List;

public interface CategoryDAO {

    void save(Category category);

    Category findById(Long id);

    List<Category> findAll();

    void delete(Long id);
}