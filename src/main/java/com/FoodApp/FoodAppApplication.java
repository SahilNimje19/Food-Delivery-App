package com.FoodApp;

import com.FoodApp.config.AppConfig;
import com.FoodApp.controller.OrderController;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class FoodAppApplication {

	public static void main(String[] args) {
		ApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
		OrderController controller = ctx.getBean(OrderController.class);
		controller.placeOrder();

	}

}
