package com.nit.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nit.config.AppConfig;
import com.nit.sbeans.GroceryStore;

public class TestApp {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext ctx= new AnnotationConfigApplicationContext(AppConfig.class);
		
		GroceryStore groceryStore=ctx.getBean(GroceryStore.class);
		
		groceryStore.showStoreDetails();
		groceryStore.calculateDiscount(1500);
	}
}
