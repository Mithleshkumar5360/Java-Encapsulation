package com.kodewala.encapsulationPracticeSet;
/*
 * Q3️.Employee Salary
	
	Create an Employee class:
	
	private salary

	setter should not allow negative salary
 */

class Employee {
	private double salary;

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		if(salary > 0) {
			this.salary = salary;
		}
	}
	public void show() {
		System.out.println("Your Salary is: "+ salary);
	}
	
}

public class EmployeeSalary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee ravi = new Employee();
		ravi.setSalary(20000);
		ravi.show();
		
		

	}

}
