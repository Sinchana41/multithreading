package com.multitreading.threadcommunication;

public class CommunicationMain {
	public static void main(String[] args) {
		ThreadCommunication resource = new ThreadCommunication();

		new Thread(() -> {
			try { 
				resource.consume(); 
				} catch (Exception e) {}
		}).start();

		new Thread(() -> {
			try { 
				resource.produce(); 
				} catch (Exception e) {}
		}).start();
	}
}
