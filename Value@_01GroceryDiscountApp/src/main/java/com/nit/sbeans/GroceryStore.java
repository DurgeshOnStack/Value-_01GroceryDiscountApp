package com.nit.sbeans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class GroceryStore {
	@Value("010")
private int storeId;
	@Value("Balaji Shop")
private String storeName;
	@Value("Delhi")
private String location;
	@Value("12")
private int discountPercentage;
	@Value("true")
private boolean homeDeliveryAvailable;
	
	public void showStoreDetails() {
		System.out.println("===Store Details===");
		System.out.println("Store ID : "+storeId);
		System.out.println("Store location : "+location);
		System.out.println("Discount percentage : "+discountPercentage);
		System.out.println("Home delivery available : "+homeDeliveryAvailable);
	}
		public void calculateDiscount(double amount) {
			double discount=(amount-((amount*discountPercentage)/100));
			System.out.println("------Bill----");
			System.out.println("Your total amount : "+amount);
			System.out.println("Your payable amount-(discount): "+discount);
			
	}
}
