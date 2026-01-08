package com.FoodApp.service;

import com.FoodApp.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private RestaurantService restaurantService;
    @Autowired
    private DelivaryService delivaryService;

    public void processOrder() {
        orderRepository.saveOrder();
        restaurantService.prepareFood();
        delivaryService.deliverOrder();
    }
}
