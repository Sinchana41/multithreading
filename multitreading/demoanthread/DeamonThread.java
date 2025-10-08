package com.multitreading.demoanthread;

public class DeamonThread extends Thread {

	public void run() {
		while (true) {
			System.out.println("Daemon thread running...");
			try { 
				Thread.sleep(500); 
			} catch (Exception e) {}
		}
	}
	public static void main(String[] args) {
		DeamonThread deamon1 = new DeamonThread();
		deamon1.setDaemon(true);
		deamon1.start();
		System.out.println("Main thread ends. JVM exits after this.");
	}

}
