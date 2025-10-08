package com.multitreading.prioritydemo;

public class PriorityDemo extends Thread {
	public void run() {
		System.out.println("Thread: " + getName() + " Priority: " + getPriority());
	}

	public static void main(String[] args) {
		PriorityDemo thread1 = new PriorityDemo();
		PriorityDemo thread2 = new PriorityDemo();
		thread1.setPriority(Thread.MIN_PRIORITY);
		thread2.setPriority(Thread.MAX_PRIORITY);
		thread1.start();
		thread2.start();
	}

}
