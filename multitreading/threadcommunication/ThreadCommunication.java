package com.multitreading.threadcommunication;

public class ThreadCommunication {
	private boolean available = false;

	public synchronized void produce() throws InterruptedException {
		System.out.println("Producing");
		available = true;
		notify(); // notify consumer
	}

	public synchronized void consume() throws InterruptedException {
		while (!available) wait(); // wait until produced
		System.out.println("Consuming");
		available = false;
	}
}
