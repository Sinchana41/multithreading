package com.order;

import java.util.LinkedList;
import java.util.Queue;

public class SharedQueue {

	private final Queue<Order> queue = new LinkedList<>();
	private final int capacity = 5;

	public synchronized void addOrder(Order order) throws InterruptedException {
		while (queue.size() == capacity) {
			wait();
		}
		queue.add(order);
		notifyAll();
	}

	public synchronized Order takeOrder() throws InterruptedException {
		while (queue.isEmpty()) {
			wait();
		}
		Order order = queue.poll();
		notifyAll();
		return order;
	}
}
