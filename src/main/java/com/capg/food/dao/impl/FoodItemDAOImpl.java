package com.capg.food.dao.impl;

import com.capg.food.dao.FoodItemDAO;
import com.capg.food.entity.FoodItem;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;

@Repository
public class FoodItemDAOImpl implements FoodItemDAO {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void save(FoodItem item) {
        entityManager.persist(item);
    }

    @Override
    public FoodItem findById(Long id) {
        return entityManager.find(FoodItem.class, id);
    }

    @Override
    public List<FoodItem> findByCategory(Long categoryId) {
        return entityManager
                .createQuery("FROM FoodItem f WHERE f.category.id = :cid", FoodItem.class)
                .setParameter("cid", categoryId)
                .getResultList();
    }

    @Override
    public void delete(Long id) {
        FoodItem item = findById(id);
        if (item != null) {
            entityManager.remove(item);
        }
    }
}