package com.kodewala.practiceOopsEncapsulation;

public class UseBankAccount1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BankAccount1 bank = new BankAccount1(1000);
		bank.deposit(5000);
		bank.withdraw(2000);
		System.out.println("Your Remaining Balance is: " +bank.getBalance());
		

	}

}
