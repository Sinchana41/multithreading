package com.multitreading.completablefuture;

import java.util.concurrent.CompletableFuture;

public class CompletableFutureDemo {
	
	public static void main(String[] args) throws Exception {
		CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> "Hello")
				                                            .thenApply(s -> s + " World");

		System.out.println(future.get()); // Hello World
	}
}
