package com.kodewala.encapsulationPracticeSet;
/*
 * Q6️.Login Credentials

	Create a User class:
	
	private username, password
	
	password should not be directly accessible
	
	provide validateLogin(inputPassword) method

 */
class User {
	private String userName = "Kodwala";
	private String password = "Kode@123";
	
	public void validateLogin(String _userName,String _password) {
		if(_userName.equals(userName) && _password.equals(password)) {
			System.out.println("Login Successfully");
		} else {
			System.out.println("UserName or Password is Incorrect");
		}
	}
}

public class Login {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		User amit = new User();
		amit.validateLogin("Kodwala", "Kode@123");
	}

}
