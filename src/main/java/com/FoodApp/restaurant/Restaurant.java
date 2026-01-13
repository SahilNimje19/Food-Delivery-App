package com.FoodApp.restaurant;

import com.FoodApp.delivery.DeliveryPartner;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Restaurant {

    @Autowired
    private DeliveryPartner dp;
    @Autowired
    private Restaurant restaurant;

    public void process () {

    }




}
