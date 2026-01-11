package com.kodewala.encapsulationPracticeSetMediumLevel;
import java.util.Scanner;

/*
 * 
	Q🔟. Encapsulated Array
	
	Create a Marks class:
	
	private integer array marks
	
	method addMark(int)
	
	method getAverage()

 */
class Student {
	private int[] marks = new int[5];
	private int index = 0;
	
	/*
	public int[] getMarks() {
		return marks;
	}
	public void setMarks(int[] marks) {
		this.marks = marks;
	}
	public int getIndex() {
		return index;
	}
	public void setIndex(int index) {
		this.index = index;
	}
	*/
	
	
	
	public void addMark(int mark) {
        if (index < marks.length) {
            marks[index++] = mark;
        }
    }
	
	public double getAverage() {
        int sum = 0;
        for (int m : marks) sum += m;
        return sum / 5.0;
    }
   
}

public class Marks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Encapuslated Array");
		Scanner sc = new Scanner(System.in);
		
		
		Student ankit = new Student();
		ankit.addMark(80);
		ankit.addMark(80);
		ankit.addMark(80);
		ankit.addMark(80);
		ankit.addMark(80);
		ankit.getAverage();

	}

}
