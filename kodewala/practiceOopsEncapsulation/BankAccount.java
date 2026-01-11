package com.kodewala.practiceOopsEncapsulation;

class UserInfo {
	
	private String accountNumber;
	private double balance;
	int depositBalance;
	int withdrawBalance;
	public UserInfo(double _balance) {
		this.balance = _balance;
	}
	public void deposit(double amount) {
		if(amount > 0) {
			balance += amount;
			System.out.println("Deposited: " + amount);
		} else {
			System.out.println("Invalid amount ");
		}
	}
	public void withdraw(double amount) {
		if(amount > 0 && amount <= balance) {
			balance -= amount;
			System.out.println("Withdrawn amount: " + amount);
		} else {
			System.out.println("Insufficient funds...");
		}
	}
	
	
	public String getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	
	
}

public class BankAccount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		UserInfo user = new UserInfo(1000);
		user.setAccountNumber("12345678");
		System.out.println("Money Deposited to "+user.getAccountNumber());
		user.deposit(500);
		System.out.println("Money Withdrawn to "+user.getAccountNumber());
		user.withdraw(200);
		System.out.println("Your Total Balance is: " + user.getBalance());
	}

}
