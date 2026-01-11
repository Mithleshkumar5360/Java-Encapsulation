package com.kodewala.encapsulationPracticeSetMediumLevel;
/*
 * 
	Q8️.Bank Withdrawal
	
	Enhance BankAccount:
	
	private balance
	
	withdraw(amount) should not allow withdrawal > balance
 */
class User {
	private double balance;
	
	public User(double _balance) {
		this.balance = _balance;
		System.out.println("Your Total Balance is: "+ balance);
	}
	public void withdraw(double amount) {
		if(amount <= balance) {
			balance -= amount;
			System.out.println("your Withdrawn amount is: " + amount);
			System.out.println("Your Remaining balance is: "+ balance);
		} else {
			System.out.println("Insufficient Fund");
		}
	}
}
public class Bank {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		User person = new User(10000);
		person.withdraw(3000);
	}

}
