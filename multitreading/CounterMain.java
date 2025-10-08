package com.multitreading;

public class CounterMain {

	public static void main(String[] args) {
		Counter counter = new Counter();

		Thread thread1 = new Thread(() -> {
			for (int i = 0; i < 10; i++) {
				System.out.println("Thread 1:"+i);
				counter.increment();
			}
		});

		Thread thread2 = new Thread(() -> {
			for (int i = 0; i < 10; i++) {
				System.out.println("Thread 2:"+i);
				counter.increment();
			}
		});

		thread1.start();
		thread2.start();

		// Wait for both threads to finish
		try {
			thread1.join();
			thread2.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		System.out.println("Final Count: " + counter.getCount());
	}
}
