package com.kodewala.encapsulationPracticeSet;
/*
 * Q4️.Read-Only Class

Create a Company class:

private companyName

initialize via constructor

provide only getter (no setter)
 */

class MNC {
	private String tcs;
	
	public MNC(String _tcs) {
		this.tcs = _tcs;
	}
	
	public String getCompany() {
		return tcs;
	}
	public void show() {
		System.out.println(tcs);
	}
}

public class Company {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Company");
		MNC mnc = new MNC("TCS Top Mnc Company");
		mnc.getCompany();
		mnc.show();
		
	}

}
