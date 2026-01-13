package com.FoodApp.bean;

import org.springframework.stereotype.Component;

@Component
public class Restaurant {
    private String name="Resturant ";

    public Restaurant() {

    }


    public void Order() {
        System.out.println(name + "Order Confirmed ");
    }
}
