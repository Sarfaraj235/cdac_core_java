package com.app.core;

public class Person {
	private String firstName, lastName;
	
	public Person(String firstName, String lastName) {
		this.firstName= firstName;
		this.lastName = lastName;
	}
	public String toString() {
		
		return "FirstName : " + firstName + " LastName : " + lastName;
	}
	
}
