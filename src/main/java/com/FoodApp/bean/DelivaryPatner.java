package com.FoodApp.bean;

import org.springframework.stereotype.Component;

@Component
public class DelivaryPatner {
    private String partnerName = "Sahil";

    public DelivaryPatner() {
    }
    public void delivary() {
        System.out.println(partnerName + " is delivering ");
    }
}
