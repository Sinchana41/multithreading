package com.order;

public class DeliveryAgent implements Runnable {

	private final SharedQueue queue;

	public DeliveryAgent(SharedQueue queue) {
		this.queue = queue;
	}

	@Override
	public void run() {
		try {
			while (true) {
				Order order = queue.takeOrder();
				System.out.println("[DeliveryAgent] Delivering " + order.getId());
				Thread.sleep(1500); // simulate delivery time
				order.setStatus("DELIVERED");
				System.out.println("[DeliveryAgent] Delivered " + order);
				Thread.yield(); // allow others
			}
		} catch (InterruptedException e) {
			System.out.println("[DeliveryAgent] Interrupted! Stopping delivery.");
		}
	}
}
