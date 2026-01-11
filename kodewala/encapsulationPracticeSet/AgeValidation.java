package com.kodewala.encapsulationPracticeSet;
/*
 * Q5️.Age Validation

	Create a Person class:
	
	private age
	
	setter allows age only between 1 and 120
 */

class Person {
	private int age;

	public void setAge(int age) {
		if(age > 0 && age <= 120) {
			this.age = age;
		}
	}
	public void show() {
		System.out.println("Person age is: " + age);
	}
}

public class AgeValidation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Person manish = new Person();
		manish.setAge(30);
		manish.show();

	}

}
