package com.capg.food.dao.impl;

import com.capg.food.dao.CategoryDAO;
import com.capg.food.entity.Category;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;

@Repository
public class CategoryDAOImpl implements CategoryDAO {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void save(Category category) {
        entityManager.persist(category);
    }

    @Override
    public Category findById(Long id) {
        return entityManager.find(Category.class, id);
    }

    @Override
    public List<Category> findAll() {
        return entityManager
                .createQuery("FROM Category", Category.class)
                .getResultList();
    }

    @Override
    public void delete(Long id) {
        Category category = findById(id);
        if (category != null) {
            entityManager.remove(category);
        }
    }
}