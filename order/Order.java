package com.order;

public class Order {

	private final int id;
	private double price;
	private String status;

	public Order(int id, double price) {
		this.id = id;
		this.price = price;
		this.status = "CREATED";
	}

	public int getId() { 
		return id; 
	}
	public double getPrice() { 
		return price; 
	}
	public void setPrice(double price) {
		this.price = price; 
	}
	public String getStatus() {
		return status; 
	}
	public void setStatus(String status) { 
		this.status = status; 
	}

	@Override
	public String toString() {
		return "Order [id=" + id + ", price=" + price + ", status=" + status + "]";
	}


}
