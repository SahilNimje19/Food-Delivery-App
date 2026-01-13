package com.FoodApp;

import com.FoodApp.bean.DelivaryPatner;
import com.FoodApp.bean.Order;
import com.FoodApp.bean.Restaurant;
import com.FoodApp.config.AppConfig;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class FoodAppApplication {

	public static void main(String[] args) {
		ApplicationContext app = new AnnotationConfigApplicationContext(AppConfig.class);
		Restaurant r = app.getBean(Restaurant.class);
		r.Order();
		DelivaryPatner dp = app.getBean(DelivaryPatner.class);
		dp.delivary();
		Order o = app.getBean(Order.class);
		o.Setorder();

	}
}
