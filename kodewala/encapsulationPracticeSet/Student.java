package com.kodewala.encapsulationPracticeSet;

class StudentDetail {
	private String name;
	private int rollNum;
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getRollNum() {
		return rollNum;
	}

	public void setRollNum(int rollNum) {
		if(rollNum <= 0) {
			System.out.println("Roll can Not be Negative");
		}else {
			this.rollNum = rollNum;
		}
		
	}
	public void showDetails() {
		System.out.println("Student Name is: "+ name);
		System.out.println("Student RollNumber is: "+ rollNum);
	}
}

public class Student {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StudentDetail student = new StudentDetail();
		student.setName("Ram");
		student.setRollNum(101);
		student.showDetails();
		//System.out.println(student.getName());
		StudentDetail kunal = new StudentDetail();
		kunal.setName("Kunal");
		kunal.setRollNum(102);
		kunal.showDetails();
		//System.out.println(student.getRollNum());

	}

}
