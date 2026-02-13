package com.studentapp.model;

import com.studentapp.service.MarkCaculator;
import com.studentapp.service.Scholarship;

public class Student extends MarkCaculator implements Scholarship{
	private int id;
	private String name;
	private int[] marks;
	private char gender;
	private String college;
	
	public static int studentcount=0;
	public final String college_code="c101";
	
	public Student(int id,String name) {
		this.id=id;
		this.name=name;
		studentcount++;
	}
	
	

	public Student(int id, String name, int[] marks, char gender, String college) {
		
		this.id = id;
		this.name = name;
		this.marks = marks;
		this.gender = gender;
		this.college = college;
		studentcount++;
	}
	
	public final void ShowWelcome() {
		System.out.println("Welcome to "+college + " (code: "+college_code+")");
	}
	
	



	@Override
	public boolean isEligible(double avg) {
		
		return avg>85;
	}
	
	

	public int getId() {
		return id;
	}



	public String getName() {
		return name;
	}



	public int[] getMarks() {
		return marks;
	}



	public char getGender() {
		return gender;
	}



	public String getCollege() {
		return college;
	}
	
	public static void showToatlStudent() {
		System.out.println("Total Student Registered: "+studentcount);
	}



	@Override
	public double calculateAverage(int[] marks) {
		double sum=0;
		for(int m:marks) {
			sum+=m;
		}
		return sum/marks.length;
	}

}
