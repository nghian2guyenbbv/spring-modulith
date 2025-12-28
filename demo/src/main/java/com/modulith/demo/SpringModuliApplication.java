package com.modulith.demo;

import com.modulith.demo.order.internal.OrderService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class SpringModuliApplication {

	public static void main(String[] args) {

		ApplicationContext context = SpringApplication.run(SpringModuliApplication.class, args);
		var orderService = context.getBean(OrderService.class);
		orderService.completeOrderAndSendEmail();
	}

}
