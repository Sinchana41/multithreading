package com.multitreading.methods;

public class ThreadMethods extends Thread{
	
	public void run() {
		try {
			System.out.println("Thread running: " + getName());
			Thread.sleep(1000); // sleep
		} catch (InterruptedException e) {
			System.out.println("Interrupted!");
		}
	}
	public static void main(String[] args) throws InterruptedException {
		ThreadMethods thread = new ThreadMethods();
		thread.start();
		thread.join(); // Wait for t to finish
		System.out.println("Main ends");
	}
}
