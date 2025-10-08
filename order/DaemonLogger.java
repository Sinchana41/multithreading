package com.order;

public class DaemonLogger extends Thread {

	public DaemonLogger() {
		setDaemon(true);
	}

	@Override
	public void run() {
		try {
			while (true) {
				System.out.println("[Logger] Auto-saving system state");
				Thread.sleep(10000);
			}
		} catch (InterruptedException e) {
			System.out.println("[Logger] Stopping...");
		}
	}
}
