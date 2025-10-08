package com.order;

import java.util.concurrent.Callable;

public class OrderProcessor {
	
	public static Callable<Double> getPriceCalculator(Order order) {
		return () -> {
			double discount = (order.getId() % 2 == 0) ? 0.1 : 0.05;
			double finalPrice = order.getPrice() * (1 - discount);
			order.setPrice(finalPrice);
			System.out.println("[Processor] Final price for Order " + order.getId() + ": " + finalPrice);
			return finalPrice;
		};
	}
}
