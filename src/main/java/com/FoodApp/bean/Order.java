package com.FoodApp.bean;

import org.springframework.stereotype.Component;

@Component
public class Order {
    private String orderName = "Chai";
    public Order() {

    }
    public void Setorder() {
        System.out.println("Order is " + orderName);
    }
}
