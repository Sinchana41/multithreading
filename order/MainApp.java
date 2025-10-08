package com.order;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class MainApp {

	public static void main(String[] args) throws Exception {
		SharedQueue queue = new SharedQueue();

		// 1. Start Restaurant (Thread)
		Restaurant restaurant = new Restaurant(queue);
		restaurant.start();

		// 2. Start Delivery Agent (Runnable via Lambda)
		Thread deliveryThread = new Thread(new DeliveryAgent(queue));
		deliveryThread.start();

		// 3. Daemon logger
		new DaemonLogger().start();

		// 4. Callable + Future for price calculation
		ExecutorService pool = Executors.newFixedThreadPool(3);
		for (int i = 1; i <= 5; i++) {
			Order order = new Order(i, 200 + i * 20);
			Future<Double> result = pool.submit(OrderProcessor.getPriceCalculator(order));
			System.out.println("[MainApp] Price calculated: " + result.get());
		}

		// Shutdown
		Thread.sleep(8000);
		deliveryThread.interrupt();
		pool.shutdown();
		restaurant.join();
		System.out.println("System shutting down...");
	}
}
