package com.kodewala.practiceOopsEncapsulation;

class Order {
	private int orderId;
	private String productName;
	
	public int getOrderId() {
		return orderId;
	}
	public void setOrderId(int orderId) {
		if(orderId > 0) {
		this.orderId = orderId;
		}
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
}
public class Driver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Order order = new Order();
		order.setOrderId(120);
		//order.orderId = -120;
		//System.out.println(order.orderId);
		order.setProductName("Iphone16");
		System.out.println(order.getOrderId());
		System.out.println(order.getProductName());
		

	}

}
