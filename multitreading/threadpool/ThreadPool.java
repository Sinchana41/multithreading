package com.multitreading.threadpool;

import java.util.concurrent.*;

public class ThreadPool {
	public static void main(String[] args) {

		ExecutorService pool = Executors.newFixedThreadPool(3);

		for (int i = 1; i <= 5; i++) {
			final int taskId = i;
			pool.execute(() -> System.out.println("Task " + taskId + " executed by " + Thread.currentThread().getName()));
		}

		pool.shutdown();
	}
}
