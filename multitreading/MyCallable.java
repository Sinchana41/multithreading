package com.multitreading;

import java.util.concurrent.*;

public class MyCallable implements Callable<Integer> {
	
	public Integer call() {
		return 42; // return some result
	}

	public static void main(String[] args) throws Exception {
		ExecutorService service = Executors.newSingleThreadExecutor();
		Future<Integer> future = service.submit(new MyCallable());
		System.out.println("Result: " + future.get());
		service.shutdown();
	}

}
