package com.capg.food.service.impl;

import com.capg.food.dao.FoodItemDAO;
import com.capg.food.dao.OrderDAO;
import com.capg.food.entity.FoodItem;
import com.capg.food.entity.FoodOrder;
import com.capg.food.service.OrderService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
@Transactional
public class OrderServiceImpl implements OrderService {

	@Autowired
    private OrderDAO orderDAO;

	@Autowired
    private FoodItemDAO foodItemDAO;

    @Override
    public void placeOrder(List<Long> foodItemIds, String customerName) {

        List<FoodItem> items = new ArrayList<>();

        for (Long id : foodItemIds) {
            FoodItem item = foodItemDAO.findById(id);
            if (item != null) {
                items.add(item);
            }
        }

        FoodOrder order = new FoodOrder(customerName, new Date(), items);
        orderDAO.save(order);

        System.out.println("Order Placed Successfully");
    }

    @Override
    public double calculateTotal(Long orderId) {

        FoodOrder order = orderDAO.findById(orderId);

        double total = 0;

        for (FoodItem item : order.getFoodItems()) {
            total += item.getPrice();
        }

        order.setTotalAmount(total);

        return total;
    }
}