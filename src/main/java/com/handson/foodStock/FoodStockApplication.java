package com.handson.foodStock;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class FoodStockApplication {

	public static void main(String[] args) {
		SpringApplication.run(FoodStockApplication.class, args);

	}

}
