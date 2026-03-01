package com.capg.food.dao.impl;

import com.capg.food.dao.OrderDAO;
import com.capg.food.entity.FoodOrder;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

@Repository
public class OrderDAOImpl implements OrderDAO {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void save(FoodOrder order) {
        entityManager.persist(order);
    }

    @Override
    public FoodOrder findById(Long id) {
        return entityManager.find(FoodOrder.class, id);
    }
}