package com.kodewala.practiceOopsEncapsulation;

public class Atm {
	private double balance = 10000;
	private String pin = "1012";
	
	public void withdraw(double withdrawBalance, String enteredPin) {
		System.out.println("Your Current Balance is: " + balance);
		
		if(enteredPin.equals(pin) && withdrawBalance <= balance) {
			balance -= withdrawBalance;
			System.out.println("Your Withdrawn Amount is: " + withdrawBalance);
			System.out.println("Your Remaining amount is: " + balance);
		} else {
			System.out.println("Error: Incorrect PIN or Insufficient funds");
		}
	}
	
	public void deposit(double amount, String enteredPin) {
		if(enteredPin.equals(pin)) {
			balance += amount;
			System.out.println("Your Deposit amount is: " + amount +"\n" +"Your New Balance is: " + balance);
		}else {
			System.out.println("Error Incorrect Pin");
		}
	}
}
