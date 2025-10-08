package com.multitreading;

public class RunnableMain {
	public static void main(String[] args) {
		Thread thread = new Thread(new MyRunnable());
		thread.start();
	}
}
