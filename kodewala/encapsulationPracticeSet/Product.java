package com.kodewala.encapsulationPracticeSet;
/*
 * Q7️. Product Price

	Create a Product class:
	
	private price
	
	method setPrice() should reject values ≤ 0
 */

class Phone {
	private int price;
	
	public Phone(int _price) {
		if(_price > 0) {
			this.price = _price;
		} else {
			System.out.println("Invalid Price ");
		}
	}
	public void show() {
		System.out.println("Price of Phone is: " + price);
	}
}
public class Product {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Phone iphone = new Phone(80000);
		iphone.show();
		
	}

}
