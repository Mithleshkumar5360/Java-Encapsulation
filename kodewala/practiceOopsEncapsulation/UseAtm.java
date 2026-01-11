package com.kodewala.practiceOopsEncapsulation;

public class UseAtm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Your History");
		Atm atm = new Atm();
		//atm.balance = 12000;
		//atm.deposit(5000, "1012");
		atm.withdraw(1000, "1012");
		atm.deposit(5000, "1012");
	}

}
