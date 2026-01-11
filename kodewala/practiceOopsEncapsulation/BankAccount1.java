package com.kodewala.practiceOopsEncapsulation;

public class BankAccount1 {
	private double balance;
	
	public BankAccount1(double _balance) {
		this.balance = _balance;
	}
	public double getBalance() {
		return balance;
	}
	
	public void deposit(double amount) {
		if(amount > 0) {
			balance += amount;
			System.out.println("Your Deposited Money is: " + amount);
		} else {
			System.out.println("Invalid Amount");
		}
	}
	public void withdraw(double amount) {
		if(amount > 0 && amount <= balance) {
			balance -= amount;
			System.out.println("You Have Withdraw: " + amount);
		}
		else {
			System.out.println("Insufficient fund");
		}
	}
}
