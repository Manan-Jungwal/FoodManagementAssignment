package com.capg.food.service;

import java.util.List;

public interface OrderService {

    void placeOrder(List<Long> foodItemIds, String customerName);

    double calculateTotal(Long orderId);
}