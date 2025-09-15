package com.app.core;

public class Student extends Person{
	private int gradYear;
	private String course;
	private double fees;
	private int marks;
	
	public Student(String firstName, String lastName, int gradYear, String course, double fees, int marks) {
		// super keyword will call superclass constructor from sub class
		super(firstName, lastName);
		this.gradYear = gradYear;
		this.course = course;
		this.fees = fees;
		this.marks = marks;
	}
	
	public String toString(){
		return super.toString() + " GradYear : " + gradYear + " Course : " + course + " Fees : " + fees + " marks :" + marks;
	}
}
