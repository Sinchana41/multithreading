package com.multitreading;

public class LifeCycle  extends Thread {

	public void run() {
		System.out.println("Running");
	}

	public static void main(String[] args) throws InterruptedException {
		LifeCycle thread = new LifeCycle();
		System.out.println("State: " + thread.getState()); // NEW
		thread.start();
		System.out.println("State after start: " + thread.getState()); // RUNNABLE
		thread.join();
		System.out.println("State after complete: " + thread.getState()); // TERMINATED
	}
}
