package com.multitreading;

public class MyRunnable implements Runnable {
	public void run() {
		System.out.println("Runnable thread: " + Thread.currentThread().getName());
	}
}
