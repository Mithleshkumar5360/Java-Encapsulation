package com.kodewala.encapsulationPracticeSetMediumLevel;
/*
 * Q9️.Immutable Class

	Create an immutable Laptop class:
	
	private final fields: brand, ram
	
	initialize using constructor
	
	no setters allowed
 */
final class Computer{
	private String brand;
	private String ram;
	
	public Computer(String _brand,String _ram) {
		this.brand = _brand;
		this.ram =_ram;
	}
	public String getBrand() {
		return brand;
	}

	public String getRam() {
		return ram;
	}
	public void show() {
		System.out.println("Your Computer Brand is: " + brand);
		System.out.println("It suported : " + ram + " ram");
	}
}
public class Laptop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Computer hp = new Computer("HP NoteBook","8gb");
		hp.show();
	}

}
