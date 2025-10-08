package com.order;

public class Restaurant extends Thread {
	private final SharedQueue queue;

	public Restaurant(SharedQueue queue) {
		this.queue = queue;
	}

	@Override
	public void run() {
		try {
			for (int i = 1; i <= 5; i++) {
				Order order = new Order(i, 100 + i * 10);
				System.out.println("[Restaurant] Preparing order " + order.getId());
				Thread.sleep(1000); // simulate cooking delay
				queue.addOrder(order);
				System.out.println("[Restaurant] Added " + order);
			}
		} catch (InterruptedException e) {
			System.out.println("[Restaurant] Interrupted!");
		}
	}
}
