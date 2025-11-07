package com.contaco.store;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class StoreApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(StoreApplication.class, args);
		// OrderService orderService = new OrderService(new StripePaymentService());
		// orderService.processOrder();

		OrderService orderService = context.getBean(OrderService.class);
		// orderService.setPaymentService(new PaypalPaymentService());
		orderService.processOrder();

	}

}
